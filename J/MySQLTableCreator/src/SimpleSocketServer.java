import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class SimpleSocketServer {

	private ServerSocket serverSocket;
	private int port;

	public SimpleSocketServer(int port) {
		this.port = port;
	}

	public void startAndRunServer() {
		try {
			System.out.println("Starting Server at port " + port + " ...");
			serverSocket = new ServerSocket(port);
			System.out.println("Listening for client connection ...");
			Socket socket = serverSocket.accept();
			RequestHandler requestHandler = new RequestHandler(socket);
			requestHandler.start();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}

class RequestHandler extends Thread {

	private Socket socket;

	RequestHandler(Socket socket) {
		this.socket = socket;
	}

	Thread ServerThread1 = new Thread(new Runnable() {

	    @Override
	    public void run() {
	        ServerSocket ServerSocketObject = null;
	        while(true)
	        {
	        try {
	            ServerSocketObject  = new ServerSocket(Your_Port_Number1);

	                Socket SocketObject = ServerSocketObject.accept();
	                // Your Code Here
	                SocketObject.close();

	        } catch (IOException e) {
	                try {
	                    ServerSocketObject.close();
	                } catch (IOException e1) {
	                    e1.printStackTrace();
	                }
	            e.printStackTrace();
	        }
	        }
	    }
	});

	Thread ServerThread2 = new Thread(new Runnable() {

	    @Override
	    public void run() {
	        ServerSocket ServerSocketObject = null;
	        while(true)
	        {
	        try {
	            ServerSocketObject  = new ServerSocket(Your_Port_Number2);

	                Socket SocketObject = ServerSocketObject.accept();
	                // Your Code Here
	                SocketObject.close();

	        } catch (IOException e) {
	                try {
	                    ServerSocketObject.close();
	                } catch (IOException e1) {
	                    e1.printStackTrace();
	                }
	            e.printStackTrace();
	        }
	        }
	    }
	});

	ServerThread1.start();
	ServerThread2.start();
}