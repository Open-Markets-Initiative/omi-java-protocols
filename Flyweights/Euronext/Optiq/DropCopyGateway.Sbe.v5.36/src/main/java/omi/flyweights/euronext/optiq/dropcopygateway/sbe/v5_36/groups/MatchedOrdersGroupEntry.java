package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_36.groups;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_36.enums.AccountTypeInternalOptional;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_36.enums.ClearingInstruction;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_36.enums.LpRoleOptional;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_36.enums.OrderSide;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_36.enums.OrderType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_36.enums.TechnicalOrigin;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_36.enums.TimeInForce;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_36.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_36.types.Flyweight;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_36.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Matched Orders Group.
 *
 * <p>
 * MatchedOrders
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class MatchedOrdersGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 140;

    /**
     * Where {@link #orderId()} starts, from the entry's start.
     */
    public static final int ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #orderSide()} starts, from the entry's start.
     */
    public static final int ORDER_SIDE_OFFSET = 8;

    /**
     * Where {@link #orderType()} starts, from the entry's start.
     */
    public static final int ORDER_TYPE_OFFSET = 9;

    /**
     * Where {@link #timeInForce()} starts, from the entry's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 10;

    /**
     * Where {@link #orderPx()} starts, from the entry's start.
     */
    public static final int ORDER_PX_OFFSET = 11;

    /**
     * Where {@link #clientId()} starts, from the entry's start.
     */
    public static final int CLIENT_ID_OFFSET = 19;

    /**
     * Where {@link #technicalOrigin()} starts, from the entry's start.
     */
    public static final int TECHNICAL_ORIGIN_OFFSET = 27;

    /**
     * Where {@link #openClose()} starts, from the entry's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 28;

    /**
     * Where {@link #clientOrderId()} starts, from the entry's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 30;

    /**
     * Where {@link #firmId()} starts, from the entry's start.
     */
    public static final int FIRM_ID_OFFSET = 38;

    /**
     * Where {@link #oePartitionIdOptional()} starts, from the entry's start.
     */
    public static final int OE_PARTITION_ID_OPTIONAL_OFFSET = 46;

    /**
     * Where {@link #logicalAccessIdOptional()} starts, from the entry's start.
     */
    public static final int LOGICAL_ACCESS_ID_OPTIONAL_OFFSET = 48;

    /**
     * Where {@link #bookInOptional()} starts, from the entry's start.
     */
    public static final int BOOK_IN_OPTIONAL_OFFSET = 52;

    /**
     * Where {@link #tradeQualifierOptional()} starts, from the entry's start.
     */
    public static final int TRADE_QUALIFIER_OPTIONAL_OFFSET = 60;

    /**
     * Where {@link #accountTypeInternalOptional()} starts, from the entry's start.
     */
    public static final int ACCOUNT_TYPE_INTERNAL_OPTIONAL_OFFSET = 61;

    /**
     * Where {@link #lpRoleOptional()} starts, from the entry's start.
     */
    public static final int LP_ROLE_OPTIONAL_OFFSET = 62;

    /**
     * Where {@link #clearingAccount()} starts, from the entry's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 63;

    /**
     * Where {@link #freeText()} starts, from the entry's start.
     */
    public static final int FREE_TEXT_OFFSET = 79;

    /**
     * Where {@link #clearingFirmIdOptional()} starts, from the entry's start.
     */
    public static final int CLEARING_FIRM_ID_OPTIONAL_OFFSET = 97;

    /**
     * Where {@link #traderId()} starts, from the entry's start.
     */
    public static final int TRADER_ID_OFFSET = 105;

    /**
     * Where {@link #originalInvestorId()} starts, from the entry's start.
     */
    public static final int ORIGINAL_INVESTOR_ID_OFFSET = 121;

    /**
     * Where {@link #crossOrderIndicatorOptional()} starts, from the entry's start.
     */
    public static final int CROSS_ORDER_INDICATOR_OPTIONAL_OFFSET = 137;

    /**
     * Where {@link #clearingInstruction()} starts, from the entry's start.
     */
    public static final int CLEARING_INSTRUCTION_OFFSET = 138;

    private final TextView clientIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView freeTextView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView clearingFirmIdOptionalView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView traderIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView originalInvestorIdView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public MatchedOrdersGroupEntry() {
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
     * orderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * orderSide
     *
     * @return the value, or null when the protocol declares none for {@link #orderSideRaw()}
     */
    public OrderSide orderSide() {
        return OrderSide.get(orderSideRaw());
    }

    /**
     * orderSide
     *
     * @return the value as it was sent
     */
    public short orderSideRaw() {
        return (short) (buffer.getByte(offset + ORDER_SIDE_OFFSET) & 0xFF);
    }

    /**
     * orderType
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * orderType
     *
     * @return the value as it was sent
     */
    public short orderTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * timeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * timeInForce
     *
     * @return the value as it was sent
     */
    public short timeInForceRaw() {
        return (short) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * orderPx
     *
     * @return the value
     */
    public long orderPx() {
        return Codec.getLongLE(buffer, offset + ORDER_PX_OFFSET);
    }

    /**
     * clientID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientId() {
        return clientIdView.wrap(buffer, offset + CLIENT_ID_OFFSET);
    }

    /**
     * clientID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clientIdRaw() {
        return Codec.getLongBE(buffer, offset + CLIENT_ID_OFFSET);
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
     * clientOrderID
     *
     * @return the value
     */
    public long clientOrderId() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * firmID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * firmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return Codec.getLongBE(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * oEPartitionID
     *
     * @return the value
     */
    public int oePartitionIdOptional() {
        return Codec.getShortLE(buffer, offset + OE_PARTITION_ID_OPTIONAL_OFFSET) & 0xFFFF;
    }

    /**
     * logicalAccessID
     *
     * @return the value
     */
    public long logicalAccessIdOptional() {
        return Codec.getIntLE(buffer, offset + LOGICAL_ACCESS_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * bookIn
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookInOptional() {
        return Codec.getLongLE(buffer, offset + BOOK_IN_OPTIONAL_OFFSET);
    }

    /**
     * TradeQualifier_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tradeQualifierOptional() {
        return buffer.getByte(offset + TRADE_QUALIFIER_OPTIONAL_OFFSET);
    }

    /**
     * UncrossingTrade
     *
     * @return bit 0 of {@link #tradeQualifierOptional()}
     */
    public boolean tradeQualifierOptionalUncrossingTrade() {
        return (tradeQualifierOptional() & 1L) != 0L;
    }

    /**
     * FirstTradePrice
     *
     * @return bit 1 of {@link #tradeQualifierOptional()}
     */
    public boolean tradeQualifierOptionalFirstTradePrice() {
        return ((tradeQualifierOptional() >>> 1) & 1L) != 0L;
    }

    /**
     * PassiveOrder
     *
     * @return bit 2 of {@link #tradeQualifierOptional()}
     */
    public boolean tradeQualifierOptionalPassiveOrder() {
        return ((tradeQualifierOptional() >>> 2) & 1L) != 0L;
    }

    /**
     * AggressiveOrder
     *
     * @return bit 3 of {@link #tradeQualifierOptional()}
     */
    public boolean tradeQualifierOptionalAggressiveOrder() {
        return ((tradeQualifierOptional() >>> 3) & 1L) != 0L;
    }

    /**
     * TradeCreationByMarketOperations
     *
     * @return bit 4 of {@link #tradeQualifierOptional()}
     */
    public boolean tradeQualifierOptionalTradeCreationByMarketOperations() {
        return ((tradeQualifierOptional() >>> 4) & 1L) != 0L;
    }

    /**
     * NAVTradeExpressedInBps
     *
     * @return bit 5 of {@link #tradeQualifierOptional()}
     */
    public boolean tradeQualifierOptionalNavTradeExpressedInBps() {
        return ((tradeQualifierOptional() >>> 5) & 1L) != 0L;
    }

    /**
     * NAVTradeExpressedInPriceCurrency
     *
     * @return bit 6 of {@link #tradeQualifierOptional()}
     */
    public boolean tradeQualifierOptionalNavTradeExpressedInPriceCurrency() {
        return ((tradeQualifierOptional() >>> 6) & 1L) != 0L;
    }

    /**
     * DeferredPublication
     *
     * @return bit 7 of {@link #tradeQualifierOptional()}
     */
    public boolean tradeQualifierOptionalDeferredPublication() {
        return ((tradeQualifierOptional() >>> 7) & 1L) != 0L;
    }

    /**
     * accountTypeInternal
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeInternalOptionalRaw()}
     */
    public AccountTypeInternalOptional accountTypeInternalOptional() {
        return AccountTypeInternalOptional.get(accountTypeInternalOptionalRaw());
    }

    /**
     * accountTypeInternal
     *
     * @return the value as it was sent
     */
    public short accountTypeInternalOptionalRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_INTERNAL_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * lPRole
     *
     * @return the value, or null when the protocol declares none for {@link #lpRoleOptionalRaw()}
     */
    public LpRoleOptional lpRoleOptional() {
        return LpRoleOptional.get(lpRoleOptionalRaw());
    }

    /**
     * lPRole
     *
     * @return the value as it was sent
     */
    public short lpRoleOptionalRaw() {
        return (short) (buffer.getByte(offset + LP_ROLE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * clearingAccount
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * freeText
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText() {
        return freeTextView.wrap(buffer, offset + FREE_TEXT_OFFSET);
    }

    /**
     * clearingFirmID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirmIdOptional() {
        return clearingFirmIdOptionalView.wrap(buffer, offset + CLEARING_FIRM_ID_OPTIONAL_OFFSET);
    }

    /**
     * clearingFirmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmIdOptionalRaw() {
        return Codec.getLongBE(buffer, offset + CLEARING_FIRM_ID_OPTIONAL_OFFSET);
    }

    /**
     * traderID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderId() {
        return traderIdView.wrap(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * originalInvestorID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalInvestorId() {
        return originalInvestorIdView.wrap(buffer, offset + ORIGINAL_INVESTOR_ID_OFFSET);
    }

    /**
     * crossOrderIndicator
     *
     * @return the value
     */
    public short crossOrderIndicatorOptional() {
        return (short) (buffer.getByte(offset + CROSS_ORDER_INDICATOR_OPTIONAL_OFFSET) & 0xFF);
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
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("orderId=").append(Long.toUnsignedString(orderId()));
        OrderSide orderSide = orderSide();
        if (orderSide == null) {
            builder.append(", orderSide=").append(orderSideRaw());
        }
        else {
            builder.append(", orderSide=").append(orderSide.name());
        }
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        builder.append(", orderPx=").append(orderPx());
        builder.append(", clientId=").append(clientId());
        TechnicalOrigin technicalOrigin = technicalOrigin();
        if (technicalOrigin == null) {
            builder.append(", technicalOrigin=").append(technicalOriginRaw());
        }
        else {
            builder.append(", technicalOrigin=").append(technicalOrigin.name());
        }
        builder.append(", openClose=").append(openClose());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", firmId=").append(firmId());
        builder.append(", oePartitionIdOptional=").append(oePartitionIdOptional());
        builder.append(", logicalAccessIdOptional=").append(logicalAccessIdOptional());
        builder.append(", bookInOptional=").append(bookInOptional());
        builder.append(", tradeQualifierOptional=").append(tradeQualifierOptional());
        AccountTypeInternalOptional accountTypeInternalOptional = accountTypeInternalOptional();
        if (accountTypeInternalOptional == null) {
            builder.append(", accountTypeInternalOptional=").append(accountTypeInternalOptionalRaw());
        }
        else {
            builder.append(", accountTypeInternalOptional=").append(accountTypeInternalOptional.name());
        }
        LpRoleOptional lpRoleOptional = lpRoleOptional();
        if (lpRoleOptional == null) {
            builder.append(", lpRoleOptional=").append(lpRoleOptionalRaw());
        }
        else {
            builder.append(", lpRoleOptional=").append(lpRoleOptional.name());
        }
        builder.append(", clearingAccount=").append(clearingAccount());
        builder.append(", freeText=").append(freeText());
        builder.append(", clearingFirmIdOptional=").append(clearingFirmIdOptional());
        builder.append(", traderId=").append(traderId());
        builder.append(", originalInvestorId=").append(originalInvestorId());
        builder.append(", crossOrderIndicatorOptional=").append(crossOrderIndicatorOptional());
        ClearingInstruction clearingInstruction = clearingInstruction();
        if (clearingInstruction == null) {
            builder.append(", clearingInstruction=").append(clearingInstructionRaw());
        }
        else {
            builder.append(", clearingInstruction=").append(clearingInstruction.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
