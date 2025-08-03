package but_univ_lille.sae302.util;

import java.beans.PropertyChangeListener;

public interface Observable {
    public void addListener(PropertyChangeListener listener);

    public void removeListener(PropertyChangeListener listener);

    public void notifyListeners(String propertyName, Object oldValue, Object newValue);
}
