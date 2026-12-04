package patterns.observer;

import java.util.ArrayList;
import java.util.List;

// Приклади підписників (кожен із них незалежний від інших)
class AuditListener implements OrderStatusListener {
    final List<String> entries = new ArrayList<>();

    public void onStatusChanged(String id, String s) {
        entries.add("AUDIT " + id + ":" + s);
    }
}
