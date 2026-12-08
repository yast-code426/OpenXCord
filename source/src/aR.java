/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Map;
import java.util.Queue;
import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.client5.http.entity.mime.MultipartEntityBuilder;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClientBuilder;
import org.apache.hc.core5.http.ClassicHttpRequest;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.io.support.ClassicRequestBuilder;
import org.apache.hc.core5.util.Timeout;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class aR {
    private final Queue<aQ> a;
    private final File a;
    private aM a;
    private aQ a;
    private String a = null;

    public aR(File file, aQ ... aQArray) {
        this.a = file;
        if (aQArray.length == 0) {
            throw new IllegalArgumentException("You must specify at least one upload source!");
        }
        this.a.addAll(Arrays.asList(aQArray));
    }

    public void a() {
        block13: {
            this.a = this.a.poll();
            this.a = this.a.a();
            RequestConfig requestConfig = RequestConfig.custom().setResponseTimeout(Timeout.ofSeconds(30L)).setConnectionRequestTimeout(Timeout.ofSeconds(5L)).build();
            try (CloseableHttpClient closeableHttpClient = HttpClientBuilder.create().setDefaultRequestConfig(requestConfig).build();){
                String string;
                MultipartEntityBuilder multipartEntityBuilder = MultipartEntityBuilder.create();
                this.a.a().applyUploadFrames(multipartEntityBuilder, this.a);
                HttpEntity httpEntity = multipartEntityBuilder.build();
                ClassicHttpRequest classicHttpRequest = ClassicRequestBuilder.post(this.a.a()).setEntity(httpEntity).build();
                for (Map.Entry<String, String> object2 : this.a.a().entrySet()) {
                    classicHttpRequest.setHeader(object2.getKey(), object2.getValue());
                }
                classicHttpRequest.setHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:109.0) Gecko/20100101 Firefox/109.0");
                classicHttpRequest.setHeader("Accept", "*/*");
                CloseableHttpResponse closeableHttpResponse = closeableHttpClient.execute(classicHttpRequest);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(closeableHttpResponse.getEntity().getContent()));
                if (closeableHttpResponse.getCode() != 200) {
                    g.a("Service %d responded with %d :(", this.a.ordinal(), closeableHttpResponse.getCode());
                    break block13;
                }
                StringBuilder stringBuilder = new StringBuilder();
                while ((string = bufferedReader.readLine()) != null) {
                    stringBuilder.append(string);
                }
                String string2 = stringBuilder.toString().trim();
                if (this.a.a() != null) {
                    string2 = this.a.a().process(string2);
                }
                this.a = string2;
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        if (!this.a.isEmpty()) {
            this.a();
        }
    }

    public String a() {
        return this.a;
    }

    public aQ a() {
        return this.a;
    }
}

