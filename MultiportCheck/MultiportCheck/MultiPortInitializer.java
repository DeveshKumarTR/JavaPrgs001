package MultiportCheck;

/*
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.Iterator;
import java.util.Set;
 */
import java.net.*;
import java.io.*;
import java.nio.*;
import java.nio.channels.*;
import java.util.*;

/**
 * @author 0123975
 *
 */
public class MultiPortInitializer {

	/**
	 * 
	 */
	public MultiPortInitializer() {
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * Selector selector = Selector.open();
		 * 
		 * int[] ports = {4000,4001,6000};
		 * 
		 * for (int port : ports) { ServerSocketChannel server =
		 * ServerSocketChannel.open(); server.configureBlocking(false);
		 * 
		 * server.socket().bind(new InetSocketAddress(port)); // we are only interested
		 * when accept evens occur on this socket server.register(selector,
		 * SelectionKey.OP_ACCEPT); }
		 * 
		 * while (selector.isOpen()) { selector.select(); Set readyKeys =
		 * selector.selectedKeys();
		 * 
		 * @SuppressWarnings("rawtypes") Iterator iterator = readyKeys.iterator(); while
		 * (iterator.hasNext()) { SelectionKey key = (SelectionKey) iterator.next(); if
		 * (key.isAcceptable()) { SocketChannel client = server.accept(); Socket socket
		 * = client.socket(); // create new thread to deal with connection (closing both
		 * socket and client when done) } } }
		 * 
		 * // tidy up selector and channels }
		 */

		// First we need to declare our Selector.
		try {
			Selector selector = Selector.open();

			// Now lets create a list of ports to listen on and start listening on them.
			int[] ports = { 1234, 4321 };

			// loop through each port in our list and bind it to a ServerSocketChannel
			for (int port : ports) {
				ServerSocketChannel serverChannel = ServerSocketChannel.open();
				serverChannel.configureBlocking(false);
				serverChannel.socket().bind(new InetSocketAddress(port));
				serverChannel.register(selector, SelectionKey.OP_ACCEPT);
			}

			// Now for the SelectionKey handling process.
			while (true) {
				selector.select();

				Iterator<SelectionKey> selectedKeys = selector.selectedKeys().iterator();
				while (selectedKeys.hasNext()) {
					SelectionKey selectedKey = selectedKeys.next();

					if (selectedKey.isAcceptable()) {
						SocketChannel socketChannel = ((ServerSocketChannel) selectedKey.channel()).accept();
						socketChannel.configureBlocking(false);
						switch (socketChannel.socket().getPort()) {
						case 1234:
							// handle connection for the first port (1234)
							break;
						case 4321:
							// handle connection for the secon port (4321)
							break;
						}
					} else if (selectedKey.isReadable()) {
						// yada yada yada
					}
				}
			}
		} catch (Exception e) {
		}
	}
}