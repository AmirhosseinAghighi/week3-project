package com.mse.expensesplit

import com.mse.expensesplit.data.Balance
import com.mse.expensesplit.data.Expense
import com.mse.expensesplit.data.Member
import com.mse.expensesplit.data.SettlementCalculator
import com.mse.expensesplit.data.Transfer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SettlementCalculatorTest {

    private val sara = Member(id = "sara", name = "سارا")
    private val ali = Member(id = "ali", name = "علی")
    private val nima = Member(id = "nima", name = "نیما")
    private val members = listOf(sara, ali, nima)

    @Test
    fun `equal split of a single expense`() {
        val expense = Expense(
            title = "تاکسی",
            amount = 90_000L,
            paidById = sara.id,
            participantIds = members.map { it.id }
        )

        val balances = SettlementCalculator.calculateBalances(members, listOf(expense))

        assertEquals(60_000L, balanceOf(balances, sara.id))
        assertEquals(-30_000L, balanceOf(balances, ali.id))
        assertEquals(-30_000L, balanceOf(balances, nima.id))
    }

    @Test
    fun `remainder toman goes to earlier participants`() {
        val expense = Expense(
            title = "خرید غذا",
            amount = 100_000L,
            paidById = ali.id,
            participantIds = listOf(sara.id, ali.id, nima.id)
        )

        val balances = SettlementCalculator.calculateBalances(members, listOf(expense))

        assertEquals(-33_334L, balanceOf(balances, sara.id))
        assertEquals(66_667L, balanceOf(balances, ali.id))
        assertEquals(-33_333L, balanceOf(balances, nima.id))
    }

    @Test
    fun `member who pays own share alone settles to nothing`() {
        val expense = Expense(
            title = "بلیت موزه",
            amount = 45_000L,
            paidById = nima.id,
            participantIds = listOf(nima.id)
        )

        val transfers = SettlementCalculator.calculateTransfers(members, listOf(expense))

        assertTrue(transfers.isEmpty())
    }

    @Test
    fun `transfers settle the guide example`() {
        val expense = Expense(
            title = "تاکسی",
            amount = 90_000L,
            paidById = sara.id,
            participantIds = members.map { it.id }
        )

        val transfers = SettlementCalculator.calculateTransfers(members, listOf(expense))

        assertEquals(2, transfers.size)
        assertEquals(Transfer("ali", "sara", 30_000L), transfers[0])
        assertEquals(Transfer("nima", "sara", 30_000L), transfers[1])
    }

    @Test
    fun `multiple expenses net into one transfer`() {
        val taxi = Expense(
            title = "تاکسی",
            amount = 90_000L,
            paidById = sara.id,
            participantIds = members.map { it.id }
        )
        val food = Expense(
            title = "خرید غذا",
            amount = 60_000L,
            paidById = ali.id,
            participantIds = members.map { it.id }
        )

        val transfers = SettlementCalculator.calculateTransfers(members, listOf(taxi, food))

        assertEquals(2, transfers.size)
        val transferred = transfers.sumOf { it.amount }
        assertEquals(50_000L, transferred)
        assertTrue(transfers.all { it.fromId == nima.id })
    }

    @Test
    fun `every transfer amount is positive`() {
        val taxi = Expense(
            title = "تاکسی",
            amount = 90_000L,
            paidById = sara.id,
            participantIds = members.map { it.id }
        )

        val transfers = SettlementCalculator.calculateTransfers(members, listOf(taxi))

        assertTrue(transfers.all { it.amount > 0 })
    }

    @Test
    fun `sum of transfers equals total imbalance`() {
        val taxi = Expense(
            title = "تاکسی",
            amount = 90_000L,
            paidById = sara.id,
            participantIds = listOf(sara.id, ali.id)
        )
        val snacks = Expense(
            title = "خوراکی",
            amount = 20_000L,
            paidById = nima.id,
            participantIds = listOf(ali.id, nima.id)
        )

        val balances = SettlementCalculator.calculateBalances(members, listOf(taxi, snacks))
        val transfers = SettlementCalculator.calculateTransfers(members, listOf(taxi, snacks))

        val positiveSum = balances.filter { it.net > 0 }.sumOf { it.net }
        assertEquals(positiveSum, transfers.sumOf { it.amount })
    }

    private fun balanceOf(balances: List<Balance>, id: String): Long =
        balances.first { it.member.id == id }.net
}
