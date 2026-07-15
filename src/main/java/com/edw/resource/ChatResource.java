package com.edw.resource;

import com.edw.model.ChatMessage;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.apache.camel.ProducerTemplate;

/**
 * <pre>
 *  com.edw.resource.ChatResource
 * </pre>
 *
 * @author Muhammad Edwin < edwin at redhat dot com >
 * 15 Jul 2026 14:23
 */
@Path("/")
public class ChatResource {

    @Inject
    ProducerTemplate producerTemplate;

    @POST
    @Path("/chat")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response chat(ChatMessage chatMessage) {
        try {
            String result = producerTemplate.requestBody("direct:chat", chatMessage.getMessage(), String.class);

            return Response.ok(new ChatMessage(result)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\":\"Processing failed: " + e.getMessage() + "\"}")
                    .build();
        }
    }

}
