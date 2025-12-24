import java.util.UUID;

public class Todo {
    private String id;
    private String title;
    private boolean completed;
    private long createdAt;

    Todo(String title) {
        id = UUID.randomUUID().toString();
        this.title = title;
        completed = false;
        createdAt = System.currentTimeMillis();
    }

    public String getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public boolean getCompleted() {
        return completed;
    }
    public long getCreatedAt() {
        return createdAt;
    }

    public void markAsCompleted(){
        completed = true;
    }

    @Override
    public String toString(){
        if (completed){
            return "[完]  " + this.title + "(ID: " + id + ")";
        } else {
            return "[未]  " + this.title + "(ID: " + id + ")";
        }
    }
}
