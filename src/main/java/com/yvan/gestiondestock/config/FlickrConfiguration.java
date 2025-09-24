package com.yvan.gestiondestock.config;

import com.flickr4java.flickr.Flickr;
import com.flickr4java.flickr.FlickrException;
import com.flickr4java.flickr.REST;
import com.flickr4java.flickr.RequestContext;
import com.flickr4java.flickr.auth.Auth;
import com.flickr4java.flickr.auth.Permission;
import com.github.scribejava.apis.FlickrApi;
import com.github.scribejava.core.builder.ServiceBuilder;
import com.github.scribejava.core.model.OAuth1AccessToken;
import com.github.scribejava.core.model.OAuth1RequestToken;
import com.github.scribejava.core.oauth.OAuth10aService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import java.io.IOException;
import java.security.cert.X509Certificate;
import java.util.Scanner;
import java.util.concurrent.ExecutionException;

@Configuration
public class FlickrConfiguration {

    @Value("${flickr.apiKey}")
    private String apiKey;

    @Value("${flickr.apiSecret}")
    private String apiSecret;

    @Value("${flickr.appKey}")
    private String appKey;

    @Value("${flickr.appSecret}")
    private String appSecret;

//// cette méthode ne fait pas partie du code il est juste la pour annulé la sécurité
//    static {
//        try {
//            TrustManager[] trustAllCerts = new TrustManager[]{
//                    new X509TrustManager() {
//                        public X509Certificate[] getAcceptedIssuers() { return new X509Certificate[0]; }
//                        public void checkClientTrusted(X509Certificate[] certs, String authType) {}
//                        public void checkServerTrusted(X509Certificate[] certs, String authType) {}
//                    }
//            };
//
//            SSLContext sc = SSLContext.getInstance("TLS");
//            sc.init(null, trustAllCerts, new java.security.SecureRandom());
//            HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
//
//            HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//
//
//    @Bean
//    public Flickr getFlickr() throws InterruptedException, ExecutionException, IOException, FlickrException {
//
//        Flickr flickr = new Flickr(apiKey, apiSecret, new REST());
//
//        OAuth10aService service = new ServiceBuilder(apiKey)
//                .apiSecret(apiSecret)
//                .callback("oob")
//                .build(FlickrApi.instance(FlickrApi.FlickrPerm.DELETE));
//
//        final Scanner scanner = new Scanner(System.in);
//
//        final OAuth1RequestToken request = service.getRequestToken();
//
//        final String authUrl = service.getAuthorizationUrl(request);
//
//        System.out.println(authUrl);
//        System.out.println("Paste it here >> ");
//
//        final String authVerifier = scanner.nextLine();
//
//        OAuth1AccessToken accessToken = service.getAccessToken(request, authVerifier);
//
//        System.out.println(accessToken.getToken());
//        System.out.println(accessToken.getTokenSecret());
//
//        Auth auth = flickr.getAuthInterface().checkToken(accessToken);
//
//        System.out.println("------------------------------");
//        System.out.println(auth.getToken());
//        System.out.println(auth.getTokenSecret());
//
//        return flickr;
//    }

    @Bean
    public Flickr getFlickr2() {
        Flickr flickr = new Flickr(apiKey, apiSecret, new REST());
        Auth auth = new Auth();
        auth.setPermission(Permission.READ);
        auth.setToken(appKey);
        auth.setTokenSecret(appSecret);
        RequestContext requestContext = RequestContext.getRequestContext();
        requestContext.setAuth(auth);
        flickr.setAuth(auth);
        return flickr;
    }
}
