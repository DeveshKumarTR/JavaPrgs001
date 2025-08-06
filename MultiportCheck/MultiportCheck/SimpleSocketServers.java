package MultiportCheck;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

//import MultiportCheck.SimpleSocketServers;

public class SimpleSocketServers {

	public SimpleSocketServers() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {

		int port1 = 9876; 
		int port2 = 9875; 

		Thread JavaServerThread1 = new Thread(new Runnable() {

			@Override
			public void run() {
				ServerSocket ServerSocketObject = null;
				Socket SocketObject = null;
				boolean initiateServer1 = true;
				while(initiateServer1)
				{
					try {
						ServerSocketObject  = new ServerSocket(port1);
						System.out.println("Ready to connect to Java port: " + port1);
						SocketObject = ServerSocketObject.accept();
						// Your Code Here
					} catch (IOException e) {
						try {
							ServerSocketObject.close();
							initiateServer1=false;
						} catch (Exception e1) {
							e1.printStackTrace();
						}
						initiateServer1=false;
						e.printStackTrace();
					}finally {
						initiateServer1=false;
						System.out.println("exited");
						System.exit(0);
					}
				}
			}
		});


		Thread PythonServerThread1 = new Thread(new Runnable() {

			@Override
			public void run() {
				ServerSocket ServerSocketObject = null;
				Socket SocketObject = null;
				boolean initiateServer2 = true;
				while(initiateServer2)
				{
					try {
						ServerSocketObject  = new ServerSocket(port2);
						System.out.println("Ready to connect to Python port: " + port2);
						SocketObject = ServerSocketObject.accept();
						// Your Code Here
					} catch (IOException e) {
						try {
							ServerSocketObject.close();
							initiateServer2=false;
						} catch (Exception e1) {
							e1.printStackTrace();
						}
						initiateServer2=false;
						e.printStackTrace();
					}finally {
						initiateServer2=false;
						System.out.println("exited");
						System.exit(0);
					}
				}
			}
		});

		JavaServerThread1.start();
		PythonServerThread1.start();

	}

}
