package com.cse.dao.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.cse.dao.StudentDao;

@Repository
public class StudentDaoImpl implements StudentDao {

	private static final String CREATE_STUDENT_TABLE = "CREATE TABLE STUDENT(SNO INT(11), SNAME VARCHAR(255), SMARK FLOAT)";
	private static final String DROP_STUDENT_TABLE = "DROP TABLE STUDENT";
	private static final String INSERT_STUDENT_RECORDS = "INSERT INTO STUDENT VALUES(?,?,?) ";
	private static final String DELETE_STUDENT_RECORDS = "DELETE FROM  STUDENT WHERE SNO=?";
	private static final String UPDATE_STUDENT_RECORDS = "UPDATE  STUDENT SET SNAME=?, SMARK=? WHERE SNO=?";
	private static final String SELeCT_STUDENT_ONE_RECORD = "SELECT * FROM STUDENT WHERE SNO=?";
	private static final String SELECT_ALL_STUDENT_RECORD = "SELECT * FROM STUDENT";

	@Autowired
	private JdbcTemplate jt;

	public void createStudentTable() {
		// TODO Auto-generated method stub
		jt.execute(CREATE_STUDENT_TABLE);
	}

	public void dropStudentTable() {
		jt.execute(DROP_STUDENT_TABLE);

	}

	public int insertStudentRecords(int sno, String sname, float smarks) {
		int id = jt.update(INSERT_STUDENT_RECORDS, sno, sname, smarks);
		return id;
	}

	public int deleteStudentRecord(int sno) {
		int id = jt.update(DELETE_STUDENT_RECORDS, sno);
		return id;
	}

	public int updateStudentRecord(int sno, String sname, float smarks) {
		int id = jt.update(UPDATE_STUDENT_RECORDS, sname, smarks, sno);
		return id;
	}

	@Override
	public Map getOneRecordAsKeyAndValue(int sno) {
		Map map = jt.queryForMap(SELeCT_STUDENT_ONE_RECORD, sno);
		return map;
	}

	@Override
	public List getAllRecords() {
		List list = jt.queryForList(SELECT_ALL_STUDENT_RECORD);
		return list;
	}
}
