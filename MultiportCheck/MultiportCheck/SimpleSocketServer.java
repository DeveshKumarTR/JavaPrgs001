package MultiportCheck;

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

	@Override
	public void run() {
		try {
			System.out.println("Client Request Response being processed...");
			BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			PrintWriter out = new PrintWriter(socket.getOutputStream());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}