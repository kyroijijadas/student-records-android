package com.example.studentrecords.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.studentrecords.StudentViewModel
import com.example.studentrecords.data.Student
import com.example.studentrecords.ui.theme.StudentRecordsTheme
import com.example.studentrecords.util.validateStudent

@Composable
fun EditStudentScreen(
    viewModel: StudentViewModel,
    studentId: Int,
    onDone: () -> Unit
) {
    var student by remember { mutableStateOf<Student?>(null) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(studentId) {
        student = viewModel.getStudent(studentId)
        isLoading = false
    }

    if (isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    } else {
        EditStudentContent(
            initialStudent = student,
            onSave = { updatedStudent ->
                viewModel.updateStudent(updatedStudent)
                onDone()
            },
            onCancel = onDone
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditStudentContent(
    initialStudent: Student?,
    onSave: (Student) -> Unit,
    onCancel: () -> Unit,
    modifier: Modifier = Modifier
) {
    var name by remember(initialStudent) { mutableStateOf(initialStudent?.name ?: "") }
    var course by remember(initialStudent) { mutableStateOf(initialStudent?.course ?: "") }
    var yearText by remember(initialStudent) { mutableStateOf(initialStudent?.yearLevel?.toString() ?: "") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Edit Student") },
                navigationIcon = {
                    IconButton(onClick = onCancel) {
                        Text("←", style = MaterialTheme.typography.titleLarge)
                    }
                }
            )
        },
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (initialStudent == null) {
                Text(
                    text = "Student record not found.",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyLarge
                )
                Button(onClick = onCancel) {
                    Text("Go Back")
                }
            } else {
                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        errorMessage = null
                    },
                    label = { Text("Student Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )

                OutlinedTextField(
                    value = course,
                    onValueChange = {
                        course = it
                        errorMessage = null
                    },
                    label = { Text("Course") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )

                OutlinedTextField(
                    value = yearText,
                    onValueChange = {
                        yearText = it
                        errorMessage = null
                    },
                    label = { Text("Year Level") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number,
                        imeAction = ImeAction.Done
                    )
                )

                if (errorMessage != null) {
                    Text(
                        text = errorMessage!!,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End)
                ) {
                    OutlinedButton(
                        onClick = onCancel,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Cancel")
                    }

                    Button(
                        onClick = {
                            val validatedError = validateStudent(name, course, yearText)
                            val error = validatedError ?: if (name.isBlank()) {
                                "Name cannot be empty"
                            } else if (course.isBlank()) {
                                "Course cannot be empty"
                            } else if (yearText.toIntOrNull() == null || (yearText.toIntOrNull() ?: 0) <= 0) {
                                "Please enter a valid year level"
                            } else {
                                null
                            }

                            if (error != null) {
                                errorMessage = error
                            } else {
                                val updatedStudent = initialStudent.copy(
                                    name = name.trim(),
                                    course = course.trim(),
                                    yearLevel = yearText.trim().toInt()
                                )
                                onSave(updatedStudent)
                            }
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Save Changes")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EditStudentScreenPreview() {
    StudentRecordsTheme {
        EditStudentContent(
            initialStudent = Student(
                id = 1,
                name = "John Doe",
                course = "BS Computer Science",
                yearLevel = 3
            ),
            onSave = {},
            onCancel = {}
        )
    }
}
