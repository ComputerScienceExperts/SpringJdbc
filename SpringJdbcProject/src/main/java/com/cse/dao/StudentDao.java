package com.cse.dao;

import java.util.List;
import java.util.Map;

public interface StudentDao {

	public void createStudentTable();

	public void dropStudentTable();

	public int insertStudentRecords(int sno, String sname, float smarks);

	public int deleteStudentRecord(int sno);

	public int updateStudentRecord(int sno, String sname, float smarks);

	public Map getOneRecordAsKeyAndValue(int sno);

	public List getAllRecords();

}
