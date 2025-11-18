package com.cse;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.cse.config.AppConfig;
import com.cse.dao.StudentDao;
import com.cse.dao.impl.StudentDaoImpl;

public class App {
	public static void main(String[] args) {
		ApplicationContext ac = new AnnotationConfigApplicationContext(AppConfig.class);
		StudentDao dao = ac.getBean("studentDaoImpl", StudentDaoImpl.class);

		dao.createStudentTable();
		System.out.println("Table is created");

		/*
		 * dao.dropStudentTable(); System.out.println("Table is Drop");
		 */

		/*
		 * int id = dao.insertStudentRecords(104, "sushila", 33.5f); if (id == 0) {
		 * System.out.println("Record Not Inserted"); } else {
		 * System.out.println("Record Insert"); }
		 */

		/*
		 * int id = dao.deleteStudentRecord(104); if (id == 0) {
		 * System.out.println("Record Not Deleteed"); } else {
		 * System.out.println("Record Deleteed"); }
		 */

		/*
		 * int id = dao.updateStudentRecord(103, "kiran kumari", 234.5f); if (id == 0) {
		 * System.out.println("Record Not Updated"); } else {
		 * System.out.println("Record Updated"); }
		 */

		/*
		 * Map map = dao.getOneRecordAsKeyAndValue(103);
		 * 
		 * System.out.println(map);
		 */

		/*
		 * List list=dao.getAllRecords(); list.forEach(e -> System.out.println(e));
		 */

	}
}
