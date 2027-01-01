package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.groups;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.enums.AccountType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.enums.ClearingInstruction;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.enums.TechnicalOrigin;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.enums.TradingCapacityOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Cross Clearing Fields Group.
 *
 * <p>
 * ClearingFieldsX
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class CrossClearingFieldsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 43;

    /**
     * Where {@link #clearingFirmId()} starts, from the entry's start.
     */
    public static final int CLEARING_FIRM_ID_OFFSET = 0;

    /**
     * Where {@link #longClientId()} starts, from the entry's start.
     */
    public static final int LONG_CLIENT_ID_OFFSET = 8;

    /**
     * Where {@link #accountNumber()} starts, from the entry's start.
     */
    public static final int ACCOUNT_NUMBER_OFFSET = 24;

    /**
     * Where {@link #technicalOrigin()} starts, from the entry's start.
     */
    public static final int TECHNICAL_ORIGIN_OFFSET = 36;

    /**
     * Where {@link #openClose()} starts, from the entry's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 37;

    /**
     * Where {@link #clearingInstruction()} starts, from the entry's start.
     */
    public static final int CLEARING_INSTRUCTION_OFFSET = 39;

    /**
     * Where {@link #accountType()} starts, from the entry's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 41;

    /**
     * Where {@link #tradingCapacityOptional()} starts, from the entry's start.
     */
    public static final int TRADING_CAPACITY_OPTIONAL_OFFSET = 42;

    private final TextView clearingFirmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView longClientIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView accountNumberView = new TextView(12, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public CrossClearingFieldsGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * clearingFirmID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirmId() {
        return clearingFirmIdView.wrap(buffer, offset + CLEARING_FIRM_ID_OFFSET);
    }

    /**
     * clearingFirmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmIdRaw() {
        return Codec.getLongBE(buffer, offset + CLEARING_FIRM_ID_OFFSET);
    }

    /**
     * longClientID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView longClientId() {
        return longClientIdView.wrap(buffer, offset + LONG_CLIENT_ID_OFFSET);
    }

    /**
     * accountNumber
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountNumber() {
        return accountNumberView.wrap(buffer, offset + ACCOUNT_NUMBER_OFFSET);
    }

    /**
     * technicalOrigin
     *
     * @return the value, or null when the protocol declares none for {@link #technicalOriginRaw()}
     */
    public TechnicalOrigin technicalOrigin() {
        return TechnicalOrigin.get(technicalOriginRaw());
    }

    /**
     * technicalOrigin
     *
     * @return the value as it was sent
     */
    public short technicalOriginRaw() {
        return (short) (buffer.getByte(offset + TECHNICAL_ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * OpenClose_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short openClose() {
        return Codec.getShortLE(buffer, offset + OPEN_CLOSE_OFFSET);
    }

    /**
     * FieldActivelyUsed
     *
     * @return bit 0 of {@link #openClose()}
     */
    public boolean openCloseFieldActivelyUsed() {
        return (openClose() & 1L) != 0L;
    }

    /**
     * Leg1
     *
     * @return bit 1 of {@link #openClose()}
     */
    public boolean openCloseLeg1() {
        return ((openClose() >>> 1) & 1L) != 0L;
    }

    /**
     * Leg2
     *
     * @return bit 2 of {@link #openClose()}
     */
    public boolean openCloseLeg2() {
        return ((openClose() >>> 2) & 1L) != 0L;
    }

    /**
     * Leg3
     *
     * @return bit 3 of {@link #openClose()}
     */
    public boolean openCloseLeg3() {
        return ((openClose() >>> 3) & 1L) != 0L;
    }

    /**
     * Leg4
     *
     * @return bit 4 of {@link #openClose()}
     */
    public boolean openCloseLeg4() {
        return ((openClose() >>> 4) & 1L) != 0L;
    }

    /**
     * Leg5
     *
     * @return bit 5 of {@link #openClose()}
     */
    public boolean openCloseLeg5() {
        return ((openClose() >>> 5) & 1L) != 0L;
    }

    /**
     * Leg6
     *
     * @return bit 6 of {@link #openClose()}
     */
    public boolean openCloseLeg6() {
        return ((openClose() >>> 6) & 1L) != 0L;
    }

    /**
     * Leg7
     *
     * @return bit 7 of {@link #openClose()}
     */
    public boolean openCloseLeg7() {
        return ((openClose() >>> 7) & 1L) != 0L;
    }

    /**
     * Leg8
     *
     * @return bit 8 of {@link #openClose()}
     */
    public boolean openCloseLeg8() {
        return ((openClose() >>> 8) & 1L) != 0L;
    }

    /**
     * Leg9
     *
     * @return bit 9 of {@link #openClose()}
     */
    public boolean openCloseLeg9() {
        return ((openClose() >>> 9) & 1L) != 0L;
    }

    /**
     * 6 reserved bits
     *
     * @return bits 10 through 15 of {@link #openClose()}
     */
    public int openCloseReserved11To() {
        return (int) ((openClose() >>> 10) & 0x3FL);
    }

    /**
     * clearingInstruction
     *
     * @return the value, or null when the protocol declares none for {@link #clearingInstructionRaw()}
     */
    public ClearingInstruction clearingInstruction() {
        return ClearingInstruction.get(clearingInstructionRaw());
    }

    /**
     * clearingInstruction
     *
     * @return the value as it was sent
     */
    public int clearingInstructionRaw() {
        return Codec.getShortLE(buffer, offset + CLEARING_INSTRUCTION_OFFSET) & 0xFFFF;
    }

    /**
     * accountType
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * accountType
     *
     * @return the value as it was sent
     */
    public short accountTypeRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * tradingCapacity
     *
     * @return the value, or null when the protocol declares none for {@link #tradingCapacityOptionalRaw()}
     */
    public TradingCapacityOptional tradingCapacityOptional() {
        return TradingCapacityOptional.get(tradingCapacityOptionalRaw());
    }

    /**
     * tradingCapacity
     *
     * @return the value as it was sent
     */
    public short tradingCapacityOptionalRaw() {
        return (short) (buffer.getByte(offset + TRADING_CAPACITY_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("clearingFirmId=").append(clearingFirmId());
        builder.append(", longClientId=").append(longClientId());
        builder.append(", accountNumber=").append(accountNumber());
        TechnicalOrigin technicalOrigin = technicalOrigin();
        if (technicalOrigin == null) {
            builder.append(", technicalOrigin=").append(technicalOriginRaw());
        }
        else {
            builder.append(", technicalOrigin=").append(technicalOrigin.name());
        }
        builder.append(", openClose=").append(openClose());
        ClearingInstruction clearingInstruction = clearingInstruction();
        if (clearingInstruction == null) {
            builder.append(", clearingInstruction=").append(clearingInstructionRaw());
        }
        else {
            builder.append(", clearingInstruction=").append(clearingInstruction.name());
        }
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        TradingCapacityOptional tradingCapacityOptional = tradingCapacityOptional();
        if (tradingCapacityOptional == null) {
            builder.append(", tradingCapacityOptional=").append(tradingCapacityOptionalRaw());
        }
        else {
            builder.append(", tradingCapacityOptional=").append(tradingCapacityOptional.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
