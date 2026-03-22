package com.app.web_server.http;

import java.util.Map;

public class HTMLGenerator {
    public static String generateHtml(Request req) {
        StringBuilder headersHtml = new StringBuilder();

        for (Map.Entry<String, String> entry : req.getHeaders().entrySet()) {
            headersHtml.append("<tr><td>")
                    .append(entry.getKey())
                    .append("</td><td>")
                    .append(entry.getValue())
                    .append("</td></tr>");
        }

        return """
            <html>
            <head>
                <style>
                    body { font-family: Arial; background:#0f172a; color:white; padding:20px;}
                    .card { background:#1e293b; padding:20px; border-radius:10px; margin-bottom:20px;}
                    table { width:100%%; }
                    td { padding:8px; border-bottom:1px solid #444; }
                    .method { font-weight:bold; color:#38bdf8; }
                </style>
            </head>
            <body>

            <div class="card">
                <h2>Request Line</h2>
                <span class="method">%s</span> %s %s
            </div>

            <div class="card">
                <h2>Headers</h2>
                <table>%s</table>
            </div>

            </body>
            </html>
        """.formatted(
                req.getMethod(),
                req.getUrl(),
                req.getVersion(),
                headersHtml.toString()
        );
    }
}
