package com.todo.tests;

import java.io.IOException;

import org.testng.annotations.Test;

import com.todo.pages.ToDosPage;
import com.todo.utils.Setup;

public class ToDosTest extends Setup{

	public ToDosTest() throws IOException {
		super();
	}

	ToDosPage toDosPage;
	
	@Test
	public void iAddTodo() throws IOException {
		toDosPage = new ToDosPage();
		
		toDosPage.submitTodo(prop.getProperty("todo1"));
	}
}
