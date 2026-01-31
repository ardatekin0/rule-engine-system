package domain;

import java.util.Map;

public interface Event {
    String getType();
    Map<String, Object> getData();
}
