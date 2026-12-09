package com.niloy.focentra.ui.components

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@Composable
fun SkipRevisionDialog(
    subjectName: String,
    chapterName: String,
    currentSkipCount: Int,
    onDismiss: () -> Unit,
    onConfirmSkip: (reason: String, recapTimestamp: Long) -> Unit
) {
    val context = LocalContext.current
    var reasonText by remember { mutableStateOf("") }
    var selectedCal by remember {
        mutableStateOf(
            Calendar.getInstance().apply {
                add(Calendar.DAY_OF_MONTH, 1)
                set(Calendar.HOUR_OF_DAY, 9)
                set(Calendar.MINUTE, 0)
            }
        )
    }
    var errorMessage by remember { mutableStateOf("") }

    val dateFormat = remember(selectedCal.timeInMillis) {
        SimpleDateFormat("EEE, MMM d, yyyy 'at' hh:mm a", Locale.getDefault()).format(selectedCal.time)
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            Button(
                onClick = {
                    if (currentSkipCount >= 5) {
                        errorMessage = "Maximum 5 dismissals allowed for this chapter."
                        return@Button
                    }
                    if (reasonText.isBlank()) {
                        errorMessage = "Please enter the reason for skipping."
                        return@Button
                    }
                    if (selectedCal.timeInMillis <= System.currentTimeMillis()) {
                        errorMessage = "Recap time must be in the future."
                        return@Button
                    }
                    if (selectedCal.timeInMillis > System.currentTimeMillis() + 4L * 24L * 60L * 60L * 1000L) {
                        errorMessage = "Choose a reminder time within the next 4 days."
                        return@Button
                    }

                    onConfirmSkip(reasonText.trim(), selectedCal.timeInMillis)
                },
                enabled = currentSkipCount < 5,
                shape = RoundedCornerShape(10.dp)
            ) {
                Text("Confirm Skip")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        },
        title = {
            Text(
                text = "Skip Revision Task",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "$subjectName -> $chapterName",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                        )
                        Text(
                            text = "Dismissals used: $currentSkipCount/5",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = if (currentSkipCount >= 5) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                        )
                    }
                }

                if (currentSkipCount >= 5) {
                    Text(
                        text = "Maximum 5 dismissals reached. After the reminder is due, 10 hours of study for this chapter is recommended before focusing on another subject.",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.error
                    )
                } else {
                    OutlinedTextField(
                        value = reasonText,
                        onValueChange = {
                            reasonText = it
                            errorMessage = ""
                        },
                        label = { Text("Reason for Skipping (Required)") },
                        placeholder = { Text("e.g. Tomorrow Chemistry 1st Paper exam...") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        maxLines = 3
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "Select Recap Date & Time (Required):",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                        )

                        OutlinedButton(
                            onClick = {
                                val now = System.currentTimeMillis()
                                val minDate = Calendar.getInstance().apply {
                                    timeInMillis = now
                                    set(Calendar.HOUR_OF_DAY, 0)
                                    set(Calendar.MINUTE, 0)
                                    set(Calendar.SECOND, 0)
                                    set(Calendar.MILLISECOND, 0)
                                }.timeInMillis
                                val maxDate = minDate + 5L * 24L * 60L * 60L * 1000L - 1L
                                DatePickerDialog(
                                    context,
                                    { _, year, month, dayOfMonth ->
                                        selectedCal = Calendar.getInstance().apply {
                                            timeInMillis = selectedCal.timeInMillis
                                            set(Calendar.YEAR, year)
                                            set(Calendar.MONTH, month)
                                            set(Calendar.DAY_OF_MONTH, dayOfMonth)
                                        }
                                        errorMessage = ""
                                    },
                                    selectedCal.get(Calendar.YEAR),
                                    selectedCal.get(Calendar.MONTH),
                                    selectedCal.get(Calendar.DAY_OF_MONTH)
                                ).apply {
                                    datePicker.minDate = minDate
                                    datePicker.maxDate = maxDate
                                }.show()
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(Icons.Default.Event, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Select Date (${SimpleDateFormat("MMM d, yyyy", Locale.getDefault()).format(selectedCal.time)})")
                        }

                        OutlinedButton(
                            onClick = {
                                TimePickerDialog(
                                    context,
                                    { _, hourOfDay, minute ->
                                        selectedCal = Calendar.getInstance().apply {
                                            timeInMillis = selectedCal.timeInMillis
                                            set(Calendar.HOUR_OF_DAY, hourOfDay)
                                            set(Calendar.MINUTE, minute)
                                        }
                                        errorMessage = ""
                                    },
                                    selectedCal.get(Calendar.HOUR_OF_DAY),
                                    selectedCal.get(Calendar.MINUTE),
                                    false
                                ).show()
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(Icons.Default.Schedule, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Select Time (${SimpleDateFormat("hh:mm a", Locale.getDefault()).format(selectedCal.time)})")
                        }

                        Text(
                            text = "Scheduled: $dateFormat",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    if (errorMessage.isNotBlank()) {
                        Text(
                            text = errorMessage,
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        }
    )
}
