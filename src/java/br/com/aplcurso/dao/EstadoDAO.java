package br.com.aplcurso.dao;

import br.com.aplcurso.model.Estado;
import br.com.aplcurso.utils.SingleConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

public class EstadoDAO {

    private Connection connection;

    public EstadoDAO() {

        connection = SingleConnection.getConnection();
    }

    public void salvar(Estado estado) {

    String sql =
    "insert into estado(nomeestado, siglaestado) values (?, ?)";

    try {

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setString(1,
                estado.getNomeEstado());

        statement.setString(2,
                estado.getSiglaEstado());

        statement.executeUpdate();

        connection.commit();

        System.out.println("SALVOU COM SUCESSO");

    } catch (Exception e) {

        System.out.println("ERRO AO SALVAR");

        e.printStackTrace();
    }
}

    public List<Estado> listar() {

        List<Estado> lista = new ArrayList<>();

        String sql = "select * from estado";

        try {

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            ResultSet rs = statement.executeQuery();

            while(rs.next()){

                Estado estado = new Estado();

                estado.setId(rs.getInt("id"));

                estado.setNomeEstado(
                        rs.getString("nomeestado"));

                estado.setSiglaEstado(
                        rs.getString("siglaestado"));

                lista.add(estado);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return lista;
    }

    public Estado buscar(int id){

        Estado estado = new Estado();

        String sql =
                "select * from estado where id = ?";

        try {

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, id);

            ResultSet rs = statement.executeQuery();

            if(rs.next()){

                estado.setId(rs.getInt("id"));

                estado.setNomeEstado(
                        rs.getString("nomeEstado"));

                estado.setSiglaEstado(
                        rs.getString("siglaEstado"));
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return estado;
    }

    public void atualizar(Estado estado){

        String sql =
        "update estado set nomeEstado=?, siglaEstado=? where id=?";

        try {

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1,
                    estado.getNomeEstado());

            statement.setString(2,
                    estado.getSiglaEstado());

            statement.setInt(3,
                    estado.getId());

            statement.executeUpdate();

            connection.commit();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void excluir(int id){

        String sql =
                "delete from estado where id=?";

        try {

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, id);

            statement.executeUpdate();

            connection.commit();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}