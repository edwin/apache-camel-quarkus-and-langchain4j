package com.edw.route;

import jakarta.enterprise.context.ApplicationScoped;
import org.apache.camel.builder.RouteBuilder;

/**
 * <pre>
 *  com.edw.route.ChatRoute
 * </pre>
 *
 * @author Muhammad Edwin < edwin at redhat dot com >
 * 15 Jul 2026 12:45
 */
@ApplicationScoped
public class ChatRoute extends RouteBuilder {

    private static final String SUMMARY_PROMPT = """
            You are a helpful assistant
            """;

    @Override
    public void configure() throws Exception {
        rest("/chat")
            .post()
                .consumes("application/json")
                .produces("application/json")
                .to("direct:chat");

        from("direct:chat")
            .log("Chat summary prompt: "+SUMMARY_PROMPT)
            .log("Chat received: ${body}")
                .to("langchain4j-chat:default")
            .log("Chat processed: ${body}");
    }

}
