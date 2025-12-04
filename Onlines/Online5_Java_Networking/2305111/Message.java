import java.io.Serializable;

public class Message implements Serializable {
    private MessageType type;
    private String sender;
    private String recipient;
    private String content;
    public Message(MessageType type, String sender, String recipient, String content) {
        this.type = type;
        this.sender = sender;
        this.recipient = recipient;
        this.content = content;
    }

    public void setType(MessageType t) {
        type = t;
    }

    public void setSender(String s) {
        sender = s;
    }

    public void setRecipient(String r) {
        recipient = r;
    }

    public void setContent(String c) {
        content = c;
    }

    public MessageType getType() {
        return type;
    }

    public String getSender() {
        return sender;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getContent() {
        return content;
    }
}
