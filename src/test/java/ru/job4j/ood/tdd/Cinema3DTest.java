package ru.job4j.ood.tdd;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

import java.util.Calendar;
import java.util.List;

@Disabled("Тесты отключены. Удалить аннотацию после реализации всех методов по заданию.")
public class Cinema3DTest {
    @Test
    public void whenBuyThenGetTicket() {
        Account account = new AccountCinema();
        Cinema cinema = new Cinema3D();
        Calendar date = Calendar.getInstance();
        Ticket ticket = cinema.buy(account, 1, 1, date);
        assertThat(ticket).isEqualTo(new Ticket3D());
    }

    @Test
    public void whenAddSessionThenItExistsBetweenAllSessions() {
        Cinema cinema = new Cinema3D();
        Session session = new Session3D();
        cinema.add(session);
        List<Session> sessions = cinema.find(data -> true);
        assertThat(sessions).contains(session);
    }

    @Test
    public void whenBuyOnInvalidRowThenGetException() {
        Account account = new AccountCinema();
        Cinema cinema = new Cinema3D();
        Calendar date = Calendar.getInstance();
        assertThatThrownBy(() -> cinema.buy(account, -1, 1, date))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    public void whenNoSessionsThenGetEmpty() {
        Cinema cinema = new Cinema3D();
        List<Session> sessions = cinema.find(data -> true);
        assertThat(sessions).isEmpty();
    }

    @Test
    public void whenAnotherAccountBuySeatThenGetException() {
        Cinema cinema = new Cinema3D();
        Account firstAccount = new AccountCinema();
        Account secondAccount = new AccountCinema();
        Calendar date = Calendar.getInstance();
        cinema.buy(firstAccount, 1, 1, date);
        assertThatThrownBy(() -> cinema.buy(secondAccount, 1, 1, date))
                .isInstanceOf(IllegalStateException.class);
    }

    @Test
    public void whenAccountBuyTwoSeatsThenGetTwoTickets() {
        Cinema cinema = new Cinema3D();
        Account account = new AccountCinema();
        Calendar date = Calendar.getInstance();
        Ticket first = cinema.buy(account, 1, 1, date);
        Ticket second = cinema.buy(account, 1, 2, date);
        assertThat(first).isNotNull();
        assertThat(second).isNotNull();
    }
}