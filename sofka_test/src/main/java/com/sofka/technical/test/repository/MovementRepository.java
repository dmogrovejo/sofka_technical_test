package com.sofka.technical.test.repository;

import com.sofka.technical.test.model.Movement;
import com.sofka.technical.test.model.dto.ReportDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface MovementRepository extends JpaRepository<Movement, String> {
    @Query(value = "SELECT  SUM(VALUE) FROM BANCO.MOVEMENT WHERE ACCOUNT_ID = :accountId", nativeQuery = true)
    public Optional<BigDecimal> getBalance(@Param("accountId") String accountId);

    @Query(value = "SELECT SUM(ABS(VALUE)) "
            + "FROM BANCO.MOVEMENT "
            + " WHERE "
            + " ACCOUNT_ID = :accountId "
            + " AND MOVEMENT_TYPE='DEBITO' "
            + " AND  MOVEMENT_DATE = :dateMovement", nativeQuery = true)
    public Optional<BigDecimal> getBalanceDebit(@Param("accountId") String accountId, @Param("dateMovement") Date dateMovement);


    @Query(value = """
            select  new com.sofka.technical.test.model.dto.ReportDTO (
                to_char(m.movementDate, 'dd-mm-yyyy') as fecha,
                c.name as cliente,
                a.accountNumber as numeroCuenta ,
                a.accountType as tipoCuenta,
                a.initialBalance as saldoInicial,
                a.state as estado,
                m.movementType as tipoMovimiento,
                m.value as movimiento,
                m.balance as saldoDisponible)
            from com.sofka.technical.test.model.Movement m
                left join  m.account a
                left join  a.client c
            where m.movementDate between :fromDate AND :toDate
            order by a.accountNumber, m.movementDate
    """ )
    public List<ReportDTO> getMovements(@Param("fromDate") Date fromDate, @Param("toDate") Date toDate);




}
