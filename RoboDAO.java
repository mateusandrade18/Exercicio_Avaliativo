import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class RoboDAO {

  
    public void incluir(Robo r) throws SQLException {

        String sql = "INSERT INTO robo "
                + "(codigo, nome, ataque, defesa, energia, "
                + "vitorias, derrotas, empates, pontos, tipo) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, r.getCodigo());
            ps.setString(2, r.getNome());
            ps.setInt(3, r.getAtaque());
            ps.setInt(4, r.getDefesa());
            ps.setInt(5, r.getEnergia());
            ps.setInt(6, r.getVitorias());
            ps.setInt(7, r.getDerrotas());
            ps.setInt(8, r.getEmpates());
            ps.setInt(9, r.getPontos());
            ps.setString(10, r.getTipo());

            if (ps.executeUpdate() != 1) {
                throw new SQLException("Cadastro não confirmado.");
            }
        }
    }


    public ArrayList<Robo> listar() throws SQLException {

        ArrayList<Robo> robos = new ArrayList<>();

        String sql = "SELECT * FROM robo";

        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                int codigo = rs.getInt("codigo");
                String nome = rs.getString("nome");
                int ataque = rs.getInt("ataque");
                int defesa = rs.getInt("defesa");
                String tipo = rs.getString("tipo");

                Robo r;

                if (tipo.equals("Ofensivo")) {

                    r = new RoboOfensivo(codigo, nome, ataque, defesa);

                } else if (tipo.equals("Defensivo")) {

                    r = new RoboDefensivo(codigo, nome, ataque, defesa);

                } else if (tipo.equals("Equilibrado")) {

                    r = new RoboEquilibrado(codigo, nome, ataque, defesa);

                } else {

                    throw new SQLException("Tipo de robô inválido.");
                }

                r.restaurarEstado(
                    rs.getInt("energia"),
                    rs.getInt("vitorias"),
                    rs.getInt("derrotas"),
                    rs.getInt("empates"),
                    rs.getInt("pontos")
                );

                robos.add(r);
            }
        }

        return robos;
    }

    private void atualizar(Connection con, Robo r)
            throws SQLException {

        String sql = "UPDATE robo SET energia = ?, "
                + "vitorias = ?, derrotas = ?, "
                + "empates = ?, pontos = ? WHERE codigo = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, r.getEnergia());
            ps.setInt(2, r.getVitorias());
            ps.setInt(3, r.getDerrotas());
            ps.setInt(4, r.getEmpates());
            ps.setInt(5, r.getPontos());
            ps.setInt(6, r.getCodigo());

            if (ps.executeUpdate() != 1) {
                throw new SQLException("Atualização não confirmada.");
            }
        }
    }

  
    public void atualizar(Robo r) throws SQLException {

        try (Connection con = Conexao.conectar()) {

            atualizar(con, r);
        }
    }

    public void atualizarCombate(Robo a, Robo b)
            throws SQLException {

        try (Connection con = Conexao.conectar()) {

            con.setAutoCommit(false);

            try {

                atualizar(con, a);

            
                boolean simularFalha = false;

                if (simularFalha) {

                    System.out.println("Primeiro robô atualizado, sem commit.");

                    throw new SQLException(
                        "Falha controlada durante o combate."
                    );
                }

                atualizar(con, b);

                con.commit();

            } catch (SQLException e) {

                con.rollback();

                System.out.println("Rollback realizado. Alterações desfeitas.");

                throw e;
            }
        }
    }

    
    public void excluir(int codigo) throws SQLException {

        String sql = "DELETE FROM robo WHERE codigo = ? "
                + "AND vitorias = 0 "
                + "AND derrotas = 0 "
                + "AND empates = 0";

        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, codigo);

            if (ps.executeUpdate() != 1) {
                throw new SQLException("Exclusão não confirmada.");
            }
        }
    }
}