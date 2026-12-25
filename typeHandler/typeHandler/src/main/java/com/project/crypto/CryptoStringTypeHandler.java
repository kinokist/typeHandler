package com.project.crypto;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;

/**
 * 지정된 String 파라미터는 암호화하고 조회 결과는 복호화하는 TypeHandler.
 */
public class CryptoStringTypeHandler extends BaseTypeHandler<String> {

    private final CryptoService cryptoService;

    public CryptoStringTypeHandler() {
        this.cryptoService = CryptoProvider.getInstance();
    }

    @Override
    public void setNonNullParameter(
            PreparedStatement ps,
            int index,
            String parameter,
            JdbcType jdbcType) throws SQLException {

        try {
            ps.setString(index, cryptoService.encrypt(parameter));
        } catch (RuntimeException e) {
            throw new SQLException("Failed to encrypt parameter at index " + index, e);
        }
    }

    @Override
    public String getNullableResult(ResultSet rs, String columnName)
            throws SQLException {
        return decryptValue(rs.getString(columnName), columnName);
    }

    @Override
    public String getNullableResult(ResultSet rs, int columnIndex)
            throws SQLException {
        return decryptValue(rs.getString(columnIndex), "column index " + columnIndex);
    }

    @Override
    public String getNullableResult(CallableStatement cs, int columnIndex)
            throws SQLException {
        return decryptValue(cs.getString(columnIndex), "column index " + columnIndex);
    }

    private String decryptValue(String value, String column) throws SQLException {
        if (value == null || value.isEmpty()) {
            return value;
        }
        try {
            return cryptoService.decrypt(value);
        } catch (RuntimeException e) {
            throw new SQLException("Failed to decrypt " + column, e);
        }
    }
}
