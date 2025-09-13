import java.util.List;

public interface UI{
    public void print(String message);
    String inputString(String message);
    int inputInt(String message);
    int select(List<String> list, String message);
}