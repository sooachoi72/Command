package hw.ch22.command;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator; // Iterator 인터페이스를 사용하기 위해 import

public class MacroCommand implements Command {
    // 명령의 배열 
    private Deque<Command> commands = new ArrayDeque<>();
    private Deque<Command> commandsForRedo = new ArrayDeque<>();

    // 실행 
    @Override
    public void execute() {
    // commands.descendingIterator()를 사용하여 commands에 저장된 명령을 순서대로(역순으로) 실행한다.
        Iterator<Command> it = commands.descendingIterator();
        while (it.hasNext()) {
            Command cmd = it.next();
            cmd.execute();
        }
    }

    // 추가 
    public void append(Command cmd) {
        if (cmd == this) {
            throw new IllegalArgumentException("infinite loop caused by append");
        }
        commands.push(cmd);
    }

    public void undo() {
        // commands 에서 최근 명령을 꺼내어 commandsForRedo 에 보관하기
        // commands 가 비어 있으면 아무것도 하지 않는다.
        // commands.pop()으로 꺼낸 명령을 commandsForRedo.push()로 저장한다.
        if (!commands.isEmpty()) {
            Command cmd = commands.pop();
            commandsForRedo.push(cmd);
        }

    }

    // 재실행
    public void redo() {
        // commandsForRedo 에서 최근 명령을 꺼내어 commands 에 다시 추가한다.
        // commandsForRedo 가 비어 있으면 아무것도 하지 않는다.
        // commandsForRedo.pop()으로 꺼낸 명령을 commands.push()로 복원한다.
        if (!commandsForRedo.isEmpty()) {
            Command cmd = commandsForRedo.pop();
            commands.push(cmd);
        }
    }

    // 전부 삭제 
    public void clear() {
        commands.clear();
        commandsForRedo.clear();
    }
}
