import java.util.ArrayList;

public class Dairy {

    private String username;
    private String password;
    private boolean isLocked;
    private ArrayList<Entry>entries;

    public Dairy(String username, String password) {
        this.username = username;
        this.password = password;
        this.isLocked = true;
        this.entries = new ArrayList();
    }
public void unlockDairy(String password){
    if(password == (password)){
        isLocked = false;
    System.out.println("Diary unlocked");
    }else{
        throw "Incorrect password";
        System.out.println("Wrong password");
    }
}
public void lockDairy(){
    isLocked = true;
    System.out.println("Diary locked");
}
public void createEntry(String title, String body){
    if (!islocked){
        String Id = entries.size()+1;

        Entry newEntry = new Entry(Id,title,body);

        entries.add(newEntry);

        System.out.println("Entry created");
    }else{
        System.out.println("Diary is locked");
    }
}
public void deleteEntry(String Id){
    if(!isLocked) {
        for (int count = 0; count < entries.size((); count++)){
            Entry currentEntry = entries.get(index);
            if (currentEntry.getId() == Id) {
                entries.remove(index);
                System.out.println("Entry deleted");
                return;
            }
        }
        System.out.println("Entry not found") -
    }else {
        System.out.println("Diary is locked");
        }
    }
public Entry findEntryById(String Id ){
    for(int count = 0; count< entries.size(); count++){
        Entry currentlyEntry = entries.get(count);
        if(currntEntry.getId() == Id){
            return currentEntry;
        }
    }
    return null;
}
public void updateEntry(String Id, String newTitle, String newBody){
    if(!isLocked) {
        Entry foundEntry = findEntryById(Id);
        if (foundEntry != null) {
            foundEntry.setTitle(newTitle);
            foundEntry.setBody(newBody);
            System.out.println("Enry updated");
        } else {
            System.out.println("Entry not found");
        }
    }else{
        System.out.println("Diary is locked");
    }
}

public String grtUsername(){
    String username = "";
    return username;
}
public void setUsername(String username){
    this.username = username;
}
public String getPassword(){
    String password = "";
    return password;
}
public void setPassword(String password){
    this.password = password;
}
public ArrayList<Entry>getEntries(){
    return entries;
}
public void setEntries(ArrayLiist<Entry> entries){
        this.entries = entries;
    }
}