package org.example;

import net.openhft.chronicle.queue.ExcerptAppender;
import net.openhft.chronicle.queue.ExcerptTailer;
import net.openhft.chronicle.queue.impl.single.SingleChronicleQueue;
import net.openhft.chronicle.queue.impl.single.SingleChronicleQueueBuilder;
import org.junit.jupiter.api.Assertions;


public class QuickStart {

    public static void main(String[] args) {
        try (SingleChronicleQueue queue = SingleChronicleQueueBuilder.single("queue-dir").build()) {

            //OS.getTarget()
            String basePath = System.getProperty("user-dir") + "/getting-started";
            // Obtain an ExcerptAppender
            ExcerptAppender appender = queue.acquireAppender();

            // Writes: {msg: TestMessage}
            appender.writeDocument(w -> w.write("msg").text("TestMessage"));

            // Writes: TestMessage
            appender.writeText("TestMessage");

            ExcerptTailer tailer = queue.createTailer();

            // Reads and prints the message from the document
            tailer.readDocument(w -> System.out.println("msg: " + w.read(() -> "msg").text()));

            // Reads and compares the text message
            Assertions.assertEquals("TestMessage", tailer.readText());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
