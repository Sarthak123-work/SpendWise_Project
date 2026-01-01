package com.ServiceImplTest;

import static org.hamcrest.CoreMatchers.any;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;
//import static org.mockito.Mockito.times;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import com.DTO.ExpenseDTO;
import com.Entity.Expenses;
import com.Entity.User;
import com.Exception.UserNotFound;
import com.REPO.ExpenseRepo;
import com.REPO.UserRepo;
import com.ServiceImpl.ExpenseServiceImpl;

@ExtendWith(MockitoExtension.class)
public class ExpenseServiceImplTest {

	@Mock
	private UserRepo userRepo;

	@Mock
	private ExpenseRepo expenseRepo;

	@Mock
	private ModelMapper modelMapper;

	@InjectMocks
	private ExpenseServiceImpl espl;

	private ExpenseDTO expenseDTO;
	private Expenses expense;
	private User user;

	@BeforeEach
	public void setUp() {
		user = new User();
		user.setEmail("test@example.com");

		expenseDTO = new ExpenseDTO();
		expenseDTO.setEmail("test@example.com");
		expenseDTO.setAmount(100.0);

		expense = new Expenses();
		expense.setId(1l);
		expense.setAmount(100.0);
		expense.setUser(user);

	}

	@Test
	public void testAddExpense_Success() {
		when(userRepo.findByEmail("test@example.com")).thenReturn(user);
		when(modelMapper.map(expenseDTO, Expenses.class)).thenReturn(expense);
		when(expenseRepo.save(expense)).thenReturn(expense);

		String result = espl.addExpense(expenseDTO);

		assertEquals("Expense created successfully for user: test@example.com", result);
		verify(expenseRepo, times(1)).save(expense);

	}

	public void testAddExpense_UserNotFOund() {
		when(userRepo.findByEmail("test@example.com")).thenReturn(null);

		UserNotFound exception = assertThrows(UserNotFound.class, () -> {
			espl.addExpense(expenseDTO);
		});

		assertEquals("User not fount with this id", exception.getMessage());
		verify(expenseRepo, never()).save(any());
	}

	@Test
	public void testDeleteById_Success() {
		when(expenseRepo.findById(1L)).thenReturn(Optional.of(expense));
		String result = espl.deleteById(1L);
		assertEquals("Expense Deleted by this 1 id", result);
		verify(expenseRepo, times(1)).deleteById(1L);
	}

	@Test
	public void testDeleteById_NotFound() {
		when(expenseRepo.findById(1L)).thenReturn(Optional.empty());
		UserNotFound exception = assertThrows(UserNotFound.class, () -> {
			espl.deleteById(1L);
		});
		assertEquals("Expense not found with id: 1", exception.getMessage());
		verify(expenseRepo, never()).deleteById(any());
	}

	@Test
	public void testGetById_Success() {
		when(expenseRepo.findById(1L)).thenReturn(Optional.of(expense));
		when(modelMapper.map(expense, ExpenseDTO.class)).thenReturn(expenseDTO);
		ExpenseDTO result = espl.getById(1L);
		assertNotNull(result);
		assertEquals(expenseDTO.getEmail(), result.getEmail());
	}

	
	@Test
	public void testGetById_NotFound() {
		when(expenseRepo.findById(1L)).thenReturn(Optional.empty());
		UserNotFound exception = assertThrows(UserNotFound.class, () -> {
			espl.getById(1L);
		});
		assertEquals("Expense not found with id: 1", exception.getMessage());
	}
	
	

}
