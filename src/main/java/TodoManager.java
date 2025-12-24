import java.util.List;
import com.google.gson.Gson;

public class TodoManager {
    private List<Todo> todos;           // Todoのリスト
    private static final String FILE_PATH = "todos.json";  // 保存先ファイル
    private Gson gson;                  // JSON変換用

    public TodoManager() {
        // todosをArrayListで初期化
        // gsonをnew Gson()で初期化
        // loadFromFile()メソッドを呼び出してファイルから読み込み
    }
}
