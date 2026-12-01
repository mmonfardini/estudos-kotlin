package br.com.estudos.t13checklist

import java.time.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertTrue

// Tópico 14: testes do checklist (tópico 13). Mesma pasta de pacote do código, mas em src/test.
// Cada teste monta o cenário, executa e confere (arrange, act, assert).
class ChecklistTest {
    private val hoje = LocalDate.of(2026, 11, 30)

    @Test
    fun `documento sem entrega fica pendente e vencido fica vencido`() {
        assertEquals(Situacao.PENDENTE, Documento("Balanço", true, null, null).situacao(hoje))
        assertEquals(Situacao.VENCIDO, Documento("FGTS", true, hoje.minusDays(60), hoje.minusDays(1)).situacao(hoje))
        assertEquals(Situacao.OK, Documento("CND", true, hoje.minusDays(10), hoje.plusDays(90)).situacao(hoje))
    }

    @Test
    fun `percentual conta só os obrigatórios`() {
        val c = Checklist(hoje)
        c.adicionar(Documento("CND", true, hoje, null))
        c.adicionar(Documento("Balanço", true, null, null))
        c.adicionar(Documento("Carta de apoio", false, null, null))
        assertEquals(50, c.percentualPronto())
        assertFalse(c.podeSubmeter())
    }

    @Test
    fun `checklist vazio está pronto`() {
        val c = Checklist(hoje)
        assertEquals(100, c.percentualPronto())
        assertTrue(c.podeSubmeter())
    }

    @Test
    fun `nome repetido é recusado sem diferenciar maiúscula`() {
        val c = Checklist(hoje)
        c.adicionar(Documento("CND Federal", true, hoje, null))
        assertFailsWith<IllegalArgumentException> { c.adicionar(Documento("cnd federal", true, null, null)) }
    }
}
