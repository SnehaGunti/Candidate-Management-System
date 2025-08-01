package com.wipro.candidate.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
//import java.util.Iterator;
import java.util.Scanner;

import com.wipro.candidate.bean.CandidateBean;
import com.wipro.candidate.dao.CandidateDAO;
import com.wipro.candidate.util.WrongDataException;

public class CandidateMain {

	/**
	 * @param args
	 * @throws SQLException
	 */
	public String addCandidate(CandidateBean candBean) {
		/* candBean values came from main method */
		String result = "";
		// write code here

		try {
			if (candBean == null || candBean.getName() == "" || candBean.getName().length() < 2 || candBean.getM1() < 0
					|| candBean.getM1() > 100 || candBean.getM2() < 0 || candBean.getM2() > 100 || candBean.getM3() < 0
					|| candBean.getM3() > 100)
			{
				throw new WrongDataException();
			}
		} catch (WrongDataException e) {
			return "DATA INCORRECT";
		}
		try {
			CandidateDAO dao = new CandidateDAO();
			String id = dao.generateCandidateId(candBean.getName());
			candBean.setId(id);
			int sum = candBean.getM1() + candBean.getM2() + candBean.getM3();
			if (sum >= 240) {
				candBean.setResult("PASS");
				candBean.setGrade("DISTINCTION");
				result = "PASS";
			} else if (sum >= 180 && sum < 240) {
				candBean.setGrade("FIRST CLASS");
				candBean.setResult("PASS");
				result = "PASS";
			} else if (sum >= 150 && sum < 180) {
				candBean.setGrade("SECOND CLASS");
				candBean.setResult("PASS");
				result = "PASS";
			} else if (sum >= 105 && sum < 150) {
				candBean.setGrade("THIRD CLASS");
				candBean.setResult("PASS");
				result = "PASS";
			} else if (sum < 105) {
				candBean.setGrade("NO GRADE");
				candBean.setResult("FAIL");
				result = "FAIL";
			}
			String str=dao.addCandidate(candBean);
			if (!str.equals("SUCCESS")) {
				return "ERROR";
			} else {
				System.out.println(id + ":" + result);
				return result;
			}
		} catch (SQLException e) {
			System.out.println(e);
		}
		
		return result;
	}

	public ArrayList<CandidateBean> displayAll(String criteria) {
		ArrayList<CandidateBean> al = new ArrayList<CandidateBean>();
		
		if (criteria.equals("PASS") || criteria.equals("FAIL") ||criteria.equals("ALL")) {
			CandidateDAO dao = new CandidateDAO();
			al = dao.getByResult(criteria);
			/*for (CandidateBean candidate : al) {
                System.out.println(candidate);
            }*/
			
		} else {
			try {
				throw new WrongDataException();
			}

			catch (WrongDataException e) {
				System.out.println("DATA INCORRECT");
			}
			return null;
		}
		return al;

	}

	public static void main(String[] args)  {
		// write code here
		CandidateMain candidateMain = new CandidateMain();
		String res = "";
		Scanner sc = new Scanner(System.in);
		CandidateBean bean = new CandidateBean();
		System.out.println("Inserting data into database:");
		System.out.println("enter the name of candidate:");
		String name = sc.nextLine();
		System.out.println("enter M1:");
		int m1 = sc.nextInt();
		System.out.println("enter M2:");
		int m2 = sc.nextInt();
		System.out.println("enter M3:");
		int m3 = sc.nextInt();
		/* here id is not set */
		bean.setName(name);
		bean.setM1(m1);
		bean.setM2(m2);
		bean.setM3(m3);

		res = candidateMain.addCandidate(bean);
		 //System.out.println(res);
		System.out.println("\n--------------------------------------------------------------\n");

		ArrayList<CandidateBean> al = new ArrayList<>();
				al=candidateMain.displayAll(res);
				
		//al.add(bean);
				/*if (al != null) {
		            System.out.println("Candidates: ");
		            for (CandidateBean candidate : al) {
		                System.out.println(candidate);
		            }
		        } else {
		            System.out.println("No candidates found.");
		        }
				*/
				System.out.println("The candidate table has the below records:\n");
		Iterator<CandidateBean> it = al.iterator();
		System.out.println("ID\t"+"NAME\t"+"M1\t"+"M2\t"+"M3\t"+"RESULT\t"+"GRADE\t");
		while (it.hasNext()) {
			bean = it.next();
			System.out.println(bean.getId() + "\t" + bean.getName()+ "\t" + bean.getM1()+"\t"+bean.getM2()+ "\t"+bean.getM3()+"\t" + bean.getResult() + "\t" + bean.getGrade());

		}
		
		sc.close();
	}

}