package com.mse.expensesplit.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import com.mse.expensesplit.data.GroupStore

/**
 * One open group: its members, its expenses and the settlement result that
 * says who should pay whom. Opened by tapping a group row on the home list.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GroupScreen(
    groupId: String
) {
    val group = GroupStore.groupById(groupId)

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(group?.name ?: "گروه") })
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            if (group == null) {
                Text("گروه پیدا نشد", style = MaterialTheme.typography.bodyLarge)
            } else if (group.expenses.isEmpty()) {
                Text(
                    "این گروه هنوز خرجی ندارد",
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center
                )
            } else {
                Text(
                    "این گروه ${group.expenses.size} خرج دارد",
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
