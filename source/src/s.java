/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.IndexColorModel;
import java.awt.image.WritableRaster;

public class s {
    public BufferedImage a(BufferedImage bufferedImage) {
        BufferedImage bufferedImage2 = new BufferedImage(bufferedImage.getWidth(), bufferedImage.getHeight(), 13);
        Graphics graphics = bufferedImage2.getGraphics();
        graphics.setColor(new Color(0, 0, 0));
        graphics.fillRect(0, 0, bufferedImage2.getWidth(), bufferedImage2.getHeight());
        bufferedImage2 = this.a(bufferedImage2, 0, 0);
        bufferedImage2.createGraphics().drawImage((Image)bufferedImage, 0, 0, null);
        return bufferedImage2;
    }

    private BufferedImage a(BufferedImage bufferedImage, int n2, int n3) {
        ColorModel colorModel = bufferedImage.getColorModel();
        if (colorModel instanceof IndexColorModel) {
            IndexColorModel indexColorModel = (IndexColorModel)colorModel;
            WritableRaster writableRaster = bufferedImage.getRaster();
            int n4 = writableRaster.getSample(n2, n3, 0);
            int n5 = indexColorModel.getMapSize();
            byte[] byArray = new byte[n5];
            byte[] byArray2 = new byte[n5];
            byte[] byArray3 = new byte[n5];
            indexColorModel.getReds(byArray);
            indexColorModel.getGreens(byArray2);
            indexColorModel.getBlues(byArray3);
            IndexColorModel indexColorModel2 = new IndexColorModel(8, n5, byArray, byArray2, byArray3, n4);
            return new BufferedImage(indexColorModel2, writableRaster, bufferedImage.isAlphaPremultiplied(), null);
        }
        return bufferedImage;
    }
}

