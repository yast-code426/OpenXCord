/*
 * Decompiled with CFR 0.152.
 */
package joptsimple.internal;

import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.List;
import joptsimple.internal.Row;
import joptsimple.internal.Strings;

class Columns {
    private static final int INDENT_WIDTH = 2;
    private final int optionWidth;
    private final int descriptionWidth;

    Columns(int n2, int n3) {
        this.optionWidth = n2;
        this.descriptionWidth = n3;
    }

    List<Row> fit(Row row) {
        List<String> list = this.piecesOf(row.option, this.optionWidth);
        List<String> list2 = this.piecesOf(row.description, this.descriptionWidth);
        ArrayList<Row> arrayList = new ArrayList<Row>();
        for (int i2 = 0; i2 < Math.max(list.size(), list2.size()); ++i2) {
            arrayList.add(new Row(Columns.itemOrEmpty(list, i2), Columns.itemOrEmpty(list2, i2)));
        }
        return arrayList;
    }

    private static String itemOrEmpty(List<String> list, int n2) {
        return n2 >= list.size() ? "" : list.get(n2);
    }

    private List<String> piecesOf(String string, int n2) {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string2 : string.trim().split(Strings.LINE_SEPARATOR)) {
            arrayList.addAll(this.piecesOfEmbeddedLine(string2, n2));
        }
        return arrayList;
    }

    private List<String> piecesOfEmbeddedLine(String string, int n2) {
        ArrayList<String> arrayList = new ArrayList<String>();
        BreakIterator breakIterator = BreakIterator.getLineInstance();
        breakIterator.setText(string);
        StringBuilder stringBuilder = new StringBuilder();
        int n3 = breakIterator.first();
        int n4 = breakIterator.next();
        while (n4 != -1) {
            stringBuilder = this.processNextWord(string, stringBuilder, n3, n4, n2, arrayList);
            n3 = n4;
            n4 = breakIterator.next();
        }
        if (stringBuilder.length() > 0) {
            arrayList.add(stringBuilder.toString());
        }
        return arrayList;
    }

    private StringBuilder processNextWord(String string, StringBuilder stringBuilder, int n2, int n3, int n4, List<String> list) {
        StringBuilder stringBuilder2 = stringBuilder;
        String string2 = string.substring(n2, n3);
        if (stringBuilder2.length() + string2.length() > n4) {
            list.add(stringBuilder2.toString().replaceAll("\\s+$", ""));
            stringBuilder2 = new StringBuilder(Strings.repeat(' ', 2)).append(string2);
        } else {
            stringBuilder2.append(string2);
        }
        return stringBuilder2;
    }
}

