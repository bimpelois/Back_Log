import java.time.LocalDateTime;

public class Entry {
    private String id;
    private String title;
    private String body;
    private LocalDateTime datecreated;

    public Entry(String id, String title, String body, LocalDateTime datecreated) {
        this.id = id;
        this.title = title;
        this.body = body;
        this.datecreated = datecreated;
    }
}

public String getId(){
    String id;
    return id;
}
public String getTittle(){
    return title;
}
public String getBody(){
    return body;
}
public LocalDateTime getDateCreated(){
    LocalDateTime dateCreated;
    return dateCreated;
}
public void setTitle(String title) {
    this.title;
}
public void setBody(String body){
   this.body;
}