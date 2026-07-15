package com.edw.route;

import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import jakarta.enterprise.context.ApplicationScoped;
import org.apache.camel.builder.RouteBuilder;

import java.util.ArrayList;
import java.util.List;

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
            Always answer in Indonesian Language
            And always answer in a concise manner but with less words
            """;

    @Override
    public void configure() throws Exception {
        from("direct:chat")
            .log("Chat summary prompt: "+SUMMARY_PROMPT)
            .log("Chat received: ${body}")
                .process(exchange -> {
                    List<ChatMessage> messages = new ArrayList<>();
                    messages.add(new SystemMessage(SUMMARY_PROMPT));
                    messages.add(new UserMessage(exchange.getIn().getBody(String.class)));
                    exchange.getIn().setBody(messages);
                })
                .to("langchain4j-chat:default?chatOperation=CHAT_MULTIPLE_MESSAGES")
            .log("Chat processed: ${body}");
    }

}
