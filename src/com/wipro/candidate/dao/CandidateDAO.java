package com.wipro.candidate.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import com.wipro.candidate.bean.CandidateBean;
import com.wipro.candidate.util.DBUtil;

public class CandidateDAO {
	public String addCandidate(CandidateBean candidateBean) {
		/* FOR INSERTION*/
		String status = "";
		// write code here
		Connection con = DBUtil.getDBConn();
		try {
			PreparedStatement ps = con.prepareStatement("insert into CANDIDATE_TBL values(?,?,?,?,?,?,?)");
			ps.setString(1, candidateBean.getId());
			ps.setString(2, candidateBean.getName());
			ps.setInt(3, candidateBean.getM1());
			ps.setInt(4, candidateBean.getM2());
			ps.setInt(5, candidateBean.getM3());
			ps.setString(6, candidateBean.getResult());
			ps.setString(7, candidateBean.getGrade());
			int n=ps.executeUpdate();
			if (n!=0) {
				status = "SUCCESS";

			} else {
				status = "FALSE";
			}
			return status;
		} catch (SQLException e) {
			return "FAIL";
		}
		
	}

	public ArrayList<CandidateBean> getByResult(String criteria) {
		//USE SELECT STMT FOR RETRIEVAL/
		Connection con = DBUtil.getDBConn();
		ArrayList<CandidateBean> list = new ArrayList<CandidateBean>();
		// write code here
		ResultSet rs = null;
		try {
			if (criteria.equals("ALL")) {
				PreparedStatement ps = con.prepareStatement("select ID,Name,M1,M2,M3,Result,Grade from CANDIDATE_TBL");
				rs = ps.executeQuery();
			} else {
				if(criteria.equals("PASS")||criteria.equals("FAIL")) {
					PreparedStatement ps = con.prepareStatement("select ID,Name,M1,M2,M3,Result,Grade from CANDIDATE_TBL where Result=? ");
					ps.setString(1, criteria);
					rs = ps.executeQuery();
				}
				else
					return null;
			}
			while (rs.next()) {
				CandidateBean candidateBean = new CandidateBean();
				candidateBean.setId(rs.getString(1));
				candidateBean.setName(rs.getString(2));
				candidateBean.setM1(rs.getInt(3));
				candidateBean.setM2(rs.getInt(4));
				candidateBean.setM3(rs.getInt(5));
				candidateBean.setResult(rs.getString(6));
				candidateBean.setGrade(rs.getString(7));
				list.add(candidateBean);
			}
			//if(!criteria.equals("PASS")||!criteria.equals("FAIL")||!criteria.equals("ALL")) {
				//return null;
			//}
			/*if (list.isEmpty()) {
				return null;
			} else {
				return list;
			}*/
			} catch (SQLException e) {
				
				return null;
			}
		return list;
	}

	public String generateCandidateId(String name) throws SQLException{
		String id = "";
		Connection con = DBUtil.getDBConn();
		// write code here
		
			Statement stmt=con.createStatement();
			ResultSet rs=stmt.executeQuery("select CANDID_SEQ.nextval from Dual");
			id= name.substring(0,2).toUpperCase();
			while(rs.next())
			{
				id += rs.getString(1);
			}
			return id;
		
		/*catch(SQLException e) {
			e.printStackTrace();
		}*/
		
	}
}