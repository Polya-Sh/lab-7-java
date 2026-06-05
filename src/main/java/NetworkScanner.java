import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.*;

public class NetworkScanner {
    public static void main(String[] args) throws SocketException, UnknownHostException {
        String baseIp = "192.168.1.";
        int port = 12345;

        System.out.println("Сканируем сеть на наличие эхо-серверов...");

        for (int i = 1; i <= 254; i++) {
            String ip = baseIp + i;

            if (ip.equals(getMyIp())) continue;

            try (Socket socket = new Socket()) {
                socket.connect(new InetSocketAddress(ip, port), 500); // Таймаут 500ms
                System.out.println("✓ Найден эхо-сервер на " + ip);

                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

                out.println("ping");
                String response = in.readLine();
                System.out.println("  Ответ: " + response);

            } catch (IOException e) {
            }
        }
    }

    private static String getMyIp() throws SocketException, UnknownHostException {
        return InetAddress.getLocalHost().getHostAddress();
    }
}