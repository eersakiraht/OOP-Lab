// Tharika sree R
// 2117250020477

import java.rmi.*;

public interface TaskService extends Remote {
    String executeTask(String clientId, int duration) throws RemoteException;
}
