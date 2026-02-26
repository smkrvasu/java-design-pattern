package com.smkrvasu.lld.creational.builder;

public class HttpRequest {
    private final String url;
    private final String method;
    private final String body;
    private final String headers;

    private HttpRequest(Builder builder) {
        this.url = builder.url;
        this.method = builder.method;
        this.body = builder.body;
        this.headers = builder.headers;
    }

    public static class Builder {
        private final String url;
        private final String method;
        private String body;
        private String headers;

        public Builder(String url, String method) {
            if (url == null || url.isEmpty()) {
                throw new IllegalArgumentException("URL must not be empty");
            }
            if (method == null || method.isEmpty()) {
                throw new IllegalArgumentException("Method must not be empty");
            }
            this.url = url;
            this.method = method;
        }

        public Builder setBody(String body) {
            this.body = body;
            return this;
        }

        public Builder setHeaders(String headers) {
            this.headers = headers;
            return this;
        }

        public HttpRequest build() {
            return new HttpRequest(this);
        }
    }
}
