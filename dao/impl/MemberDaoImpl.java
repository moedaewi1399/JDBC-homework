package org.example.library.dao.impl;

import org.example.library.dao.MemberDao;
import org.example.library.model.Member;
import org.example.library.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MemberDaoImpl implements MemberDao {
    @Override
    public int addMember(Member member) {

        String sql = "INSERT INTO members(name,email) VALUES(?,?)";
                try(Connection con = DBConnection.getConnection();
                    PreparedStatement ps=con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
                        ps.setString(1,member.getName());
                        ps.setString(2, member.getEmail());
                        ps.executeUpdate();
                    ResultSet rs = ps.getGeneratedKeys();
                    int generatedId=-1;
                    if (rs.next()) {
                        generatedId = rs.getInt(1); // This is the ID created by MySQL
                    }

                    return generatedId;

                    }
                 catch (Exception e) {
                    e.printStackTrace();
                }


        return 0;
    }
    @Override
    public int updateMember(Integer id, Member member) {
        String sql="update members set name=?, email=? where id=?";
        try(Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql)){
            ps.setString(1, member.getName());
            ps.setString(2, member.getEmail());
            ps.setInt(3,id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public List<Member> getMemberList() {
        List<Member> memberList = new ArrayList<>();
        String sql = "SELECT * FROM members";
       try(Connection con = DBConnection.getConnection();
       Statement st= con.createStatement();
           ResultSet rs = st.executeQuery(sql)){
           while(rs.next()){
               memberList.add(new Member(rs.getString("name"),rs.getString("email")));

           }
        }catch(Exception e){
        e.printStackTrace();
    }
        return memberList;
    }
}
