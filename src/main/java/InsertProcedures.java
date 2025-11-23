import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.Scanner;

public class InsertProcedures {

    public static void main(String[] args) {
        try (Connection conn = OracleConnection.getConnection();
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("=== Inserção Interativa por Procedure ===");

            while (true) {
                System.out.println("\nEscolha a procedure para inserir dados:");
                System.out.println("1 - Users");
                System.out.println("2 - Sectors");
                System.out.println("3 - Sensors");
                System.out.println("4 - Sensor Readings");
                System.out.println("5 - Notifications");
                System.out.println("0 - Sair");
                System.out.print("Opção: ");

                int option = Integer.parseInt(scanner.nextLine());

                switch (option) {
                    case 1 -> insertUsers(conn, scanner);
                    case 2 -> insertSectors(conn, scanner);
                    case 3 -> insertSensors(conn, scanner);
                    case 4 -> insertSensorReadings(conn, scanner);
                    case 5 -> insertNotifications(conn, scanner);
                    case 0 -> {
                        System.out.println("Encerrando aplicação...");
                        return;
                    }
                    default -> System.out.println("Opção inválida!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ----------------- USERS -----------------
    private static void insertUsers(Connection conn, Scanner scanner) throws Exception {
        String sql = "{call PRC_INS_USER(?, ?, ?, ?, ?, ?)}";
        try (CallableStatement stmt = conn.prepareCall(sql)) {
            String[][] users = {
                    {"admin", "admin@gs.com", "123", "Administrador Geral", "11999990000", "ADMIN"},
                    {"maria", "maria@gs.com", "123", "Maria Silva", "11911112222", "MANAGER"},
                    {"joao", "joao@gs.com", "123", "João Pereira", "11922223333", "USER"},
                    {"ana", "ana@gs.com", "123", "Ana Santos", "11933334444", "USER"},
                    {"paulo", "paulo@gs.com", "123", "Paulo Ricardo", "11944445555", "USER"},
                    {"carol", "carol@gs.com", "123", "Carolina Dias", "11955556666", "USER"},
                    {"roberto", "roberto@gs.com", "123", "Roberto Lima", "11966667777", "OPERATOR"},
                    {"lara", "lara@gs.com", "123", "Lara Monteiro", "11977778888", "USER"},
                    {"felipe", "felipe@gs.com", "123", "Felipe Costa", "11988889999", "USER"},
                    {"sofia", "sofia@gs.com", "123", "Sofia Andrade", "11900001111", "USER"}
            };
            for (String[] u : users) {
                System.out.println("Pressione Enter para inserir o usuário: " + u[3]);
                scanner.nextLine();

                stmt.setString(1, u[0]);
                stmt.setString(2, u[1]);
                stmt.setString(3, u[2]);
                stmt.setString(4, u[3]);
                stmt.setString(5, u[4]);
                stmt.setString(6, u[5]);
                stmt.execute();

                System.out.println("Usuário inserido: " + u[3]);
            }
        }
    }

    // ----------------- SECTORS -----------------
    private static void insertSectors(Connection conn, Scanner scanner) throws Exception {
        String sql = "{call PRC_INS_SECTOR(?, ?, ?)}"; // agora são 3 parâmetros
        try (CallableStatement stmt = conn.prepareCall(sql)) {

            Object[][] sectors = {
                    {"Linha de Montagem 1", "Montagem de motores", 1},
                    {"Linha de Montagem 2", "Montagem de chassis", 1},
                    {"Pintura Industrial", "Setor de pintura automotiva", 2},
                    {"Soldagem", "Soldagem automatizada", 2},
                    {"Qualidade A", "Inspeção de peças finalizadas", 3},
                    {"Qualidade B", "Controle dimensional", 3},
                    {"Armazém 1", "Estoque de matéria-prima", 4},
                    {"Armazém 2", "Estoque de peças acabadas", 4},
                    {"Fundição", "Molde e fundição de componentes", 5},
                    {"Usinagem", "Acabamento de peças metálicas", 5}
            };

            for (Object[] s : sectors) {
                System.out.println("Pressione Enter para inserir o setor: " + s[0]);
                scanner.nextLine();

                stmt.setString(1, (String) s[0]); // NAME
                stmt.setString(2, (String) s[1]); // DESCRIPTION
                stmt.setInt(3, ((Number) s[2]).intValue()); // SUPERVISOR_ID

                stmt.execute();

                System.out.println("Setor inserido: " + s[0]);
            }
        }
    }



    // ----------------- SENSORS -----------------
    private static void insertSensors(Connection conn, Scanner scanner) throws Exception {
        String sql = "{call PRC_INS_SENSOR(?, ?, ?)}";
        try (CallableStatement stmt = conn.prepareCall(sql)) {
            Object[][] sensors = {
                    {1, "Temp Linha 01", "TEMPERATURE"},
                    {1, "Vibração Motor 01", "VIBRATION"},
                    {2, "Temperatura Chassi", "TEMPERATURE"},
                    {3, "Partículas de Tinta", "AIR_QUALITY"},
                    {4, "Arco Elétrico", "LIGHT"},
                    {5, "Ruído Setor A", "NOISE"},
                    {6, "Umidade Armazém", "HUMIDITY"},
                    {7, "Pressão Hidráulica", "PRESSURE"},
                    {8, "Fluxo de Ar", "FLOW"},
                    {9, "Presença Operador", "MOTION"}
            };

            for (Object[] s : sensors) {
                System.out.println("Pressione Enter para inserir o sensor: " + s[1]);
                scanner.nextLine();

                stmt.setInt(1, (Integer)s[0]);
                stmt.setString(2, (String)s[1]);
                stmt.setString(3, (String)s[2]);
                stmt.execute();

                System.out.println("Sensor inserido: " + s[1]);
            }
        }
    }

    // ----------------- SENSOR READINGS -----------------
    private static void insertSensorReadings(Connection conn, Scanner scanner) throws Exception {
        String sql = "{call PRC_INS_SENSOR_READING(?, ?, ?, ?, ?, ?, ?)}";

        try (CallableStatement stmt = conn.prepareCall(sql)) {
            Object[][] readings = {
                    {1, 42.5, 20.0, 0.0, 120, 0.8, 15.0},   // Alta temperatura motor
                    {2, 38.2, 18.0, 0.0, 110, 0.5, 30.0},   // Vibração moderada
                    {3, 45.0, 30.0, 0.0, 130, 1.5, 10.0},   // Chassi superaquecendo
                    {4, 25.1, 40.0, 0.0, 300, 0.2, 0.0},    // partículas na cabine de pintura
                    {5, 28.0, 35.0, 0.0, 90, 2.2, 0.0},     // ruído elevado
                    {6, 26.0, 60.0, 0.0, 140, 0.0, 0.0},    // umidade normal
                    {7, 50.0, 22.0, 0.0, 200, 3.5, 70.0},   // pressão hidráulica crítica
                    {8, 23.5, 45.0, 0.0, 180, 1.0, 0.0},    // fluxo de ar
                    {9, 24.3, 48.3, 0.0, 210, 0.2, 0.0},    // operador detectado
                    {10, 27.0, 55.0, 0.0, 160, 0.5, 0.0}    // normal
            };


            for (Object[] r : readings) {
                System.out.println("Pressione Enter para inserir a leitura do sensor ID: " + r[0]);
                scanner.nextLine();

                stmt.setInt(1, ((Number) r[0]).intValue());
                stmt.setDouble(2, ((Number) r[1]).doubleValue());
                stmt.setDouble(3, ((Number) r[2]).doubleValue());
                stmt.setDouble(4, ((Number) r[3]).doubleValue());
                stmt.setDouble(5, ((Number) r[4]).doubleValue());
                stmt.setDouble(6, ((Number) r[5]).doubleValue());
                stmt.setDouble(7, ((Number) r[6]).doubleValue());

                stmt.execute();

                System.out.println("Leitura inserida para sensor ID: " + r[0]);
            }
        }
    }


    // ----------------- NOTIFICATIONS -----------------
    private static void insertNotifications(Connection conn, Scanner scanner) throws Exception {
        String sql = "{call PRC_INS_NOTIFICATION(?, ?, ?, ?, ?, ?, ?, ?)}";

        try (CallableStatement stmt = conn.prepareCall(sql)) {

            Object[][] notifications = {
                    {"Temperatura Alta", "Temperatura acima do limite operacional", "TEMPERATURE", 92.5, 80.0, "CRITICAL", 1, 3},
                    {"Umidade Baixa", "Umidade abaixo do recomendado para operação", "HUMIDITY", 20.0, 30.0, "WARNING", 2, 1},
                    {"Vibração Excessiva", "Nível de vibração acima do normal", "VIBRATION", 12.1, 8.0, "CRITICAL", 1, 5},
                    {"Pressão Alta", "Pressão acima do limite seguro", "PRESSURE", 120.0, 100.0, "CRITICAL", 3, 4},
                    {"Falha Mecânica", "Componente apresentou falha mecânica", "MACHINE_STATUS", null, null, "ERROR", 4, 2},
                    {"Temperatura Normalizada", "Temperatura voltou ao nível seguro", "TEMPERATURE", 74.0, 80.0, "RESOLVED", 1, 3},
                    {"Desvio de Qualidade", "Peças apresentando defeitos acima do aceitável", "QUALITY_INDEX", 15.0, 5.0, "WARNING", 2, 6},
                    {"Sobrecarga Elétrica", "Alta carga elétrica detectada", "ELECTRIC_LOAD", 310.0, 250.0, "CRITICAL", 2, 7},
                    {"Fumaça Detectada", "Sistema detectou fumaça no setor", "SMOKE", 1.0, 0.0, "CRITICAL", 4, 8},
                    {"Manutenção Pendente", "Equipamento precisando de manutenção preventiva", "MAINTENANCE", null, null, "PENDING", 3, 9}
            };

            for (Object[] n : notifications) {

                System.out.println("Pressione Enter para inserir notificação: " + n[0]);
                scanner.nextLine();

                stmt.setString(1, (String) n[0]);        // TITLE
                stmt.setString(2, (String) n[1]);        // DESCRIPTION
                stmt.setString(3, (String) n[2]);        // METRIC
                stmt.setObject(4, n[3]);                 // MEASURED_VALUE
                stmt.setObject(5, n[4]);                 // THRESHOLD_VALUE
                stmt.setString(6, (String) n[5]);        // STATUS
                stmt.setInt(7, (Integer) n[6]);          // USER_ID
                stmt.setInt(8, (Integer) n[7]);          // SECTOR_ID

                stmt.execute();

                System.out.println("Notificação inserida: " + n[0]);
            }
        }
    }


}
