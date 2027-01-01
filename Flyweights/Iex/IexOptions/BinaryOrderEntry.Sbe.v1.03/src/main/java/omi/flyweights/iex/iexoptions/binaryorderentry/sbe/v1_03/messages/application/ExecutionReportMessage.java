package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.ContraCustomerOrFirm;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.ContraOpenClose;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.CustomerOrFirm;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.OpenClose;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.ReasonCodeOptional;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.Side;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.TradeLiquidityIndicator;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Message;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.TextView;

/**
 * Represents the ExecutionReportMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * ExecutionReportMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 154;

    /**
     * Where {@link #accountAccountOptional()} starts, from the message's start.
     */
    public static final int ACCOUNT_ACCOUNT_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 16;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 24;

    /**
     * Where {@link #marketParticipantId()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_ID_OFFSET = 28;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 32;

    /**
     * Where {@link #clearingAccountOptional()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OPTIONAL_OFFSET = 40;

    /**
     * Where {@link #customerOrFirm()} starts, from the message's start.
     */
    public static final int CUSTOMER_OR_FIRM_OFFSET = 44;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 45;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 53;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 61;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 69;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 77;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 78;

    /**
     * Where {@link #targetPartyId()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_ID_OFFSET = 79;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 83;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 87;

    /**
     * Where {@link #optionalData()} starts, from the message's start.
     */
    public static final int OPTIONAL_DATA_OFFSET = 91;

    /**
     * Where {@link #routingFirmId()} starts, from the message's start.
     */
    public static final int ROUTING_FIRM_ID_OFFSET = 107;

    /**
     * Where {@link #aiq()} starts, from the message's start.
     */
    public static final int AIQ_OFFSET = 111;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 114;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 118;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 122;

    /**
     * Where {@link #tradeLiquidityIndicator()} starts, from the message's start.
     */
    public static final int TRADE_LIQUIDITY_INDICATOR_OFFSET = 126;

    /**
     * Where {@link #feeCode()} starts, from the message's start.
     */
    public static final int FEE_CODE_OFFSET = 127;

    /**
     * Where {@link #reasonCodeOptional()} starts, from the message's start.
     */
    public static final int REASON_CODE_OPTIONAL_OFFSET = 129;

    /**
     * Where {@link #occId()} starts, from the message's start.
     */
    public static final int OCC_ID_OFFSET = 130;

    /**
     * Where {@link #contraClearingAccount()} starts, from the message's start.
     */
    public static final int CONTRA_CLEARING_ACCOUNT_OFFSET = 135;

    /**
     * Where {@link #contraClearingFirm()} starts, from the message's start.
     */
    public static final int CONTRA_CLEARING_FIRM_OFFSET = 139;

    /**
     * Where {@link #contraMpid()} starts, from the message's start.
     */
    public static final int CONTRA_MPID_OFFSET = 143;

    /**
     * Where {@link #contraOpenClose()} starts, from the message's start.
     */
    public static final int CONTRA_OPEN_CLOSE_OFFSET = 147;

    /**
     * Where {@link #contraCustomerOrFirm()} starts, from the message's start.
     */
    public static final int CONTRA_CUSTOMER_OR_FIRM_OFFSET = 148;

    /**
     * Where {@link #contraOccId()} starts, from the message's start.
     */
    public static final int CONTRA_OCC_ID_OFFSET = 149;

    private final TextView accountAccountOptionalView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView marketParticipantIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountOptionalView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView targetPartyIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView optionalDataView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView routingFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView aiqView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView feeCodeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView occIdView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView contraClearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView contraMpidView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView contraOccIdView = new TextView(5, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionReportMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountAccountOptional() {
        return accountAccountOptionalView.wrap(buffer, offset + ACCOUNT_ACCOUNT_OPTIONAL_OFFSET);
    }

    /**
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * marketParticipantId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketParticipantId() {
        return marketParticipantIdView.wrap(buffer, offset + MARKET_PARTICIPANT_ID_OFFSET);
    }

    /**
     * marketParticipantId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketParticipantIdRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_PARTICIPANT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * clOrdId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * clearingAccount
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccountOptional() {
        return clearingAccountOptionalView.wrap(buffer, offset + CLEARING_ACCOUNT_OPTIONAL_OFFSET);
    }

    /**
     * clearingAccount
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingAccountOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_ACCOUNT_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * customerOrFirm
     *
     * @return the value, or null when the protocol declares none for {@link #customerOrFirmRaw()}
     */
    public CustomerOrFirm customerOrFirm() {
        return CustomerOrFirm.get(customerOrFirmRaw());
    }

    /**
     * customerOrFirm
     *
     * @return the value as it was sent
     */
    public byte customerOrFirmRaw() {
        return buffer.getByte(offset + CUSTOMER_OR_FIRM_OFFSET);
    }

    /**
     * orderId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * execId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * tradeId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * lastPx
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * openClose
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * openClose
     *
     * @return the value as it was sent
     */
    public byte openCloseRaw() {
        return buffer.getByte(offset + OPEN_CLOSE_OFFSET);
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public byte sideRaw() {
        return buffer.getByte(offset + SIDE_OFFSET);
    }

    /**
     * targetPartyId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView targetPartyId() {
        return targetPartyIdView.wrap(buffer, offset + TARGET_PARTY_ID_OFFSET);
    }

    /**
     * targetPartyId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long targetPartyIdRaw() {
        return (Codec.getIntBE(buffer, offset + TARGET_PARTY_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * auctionId
     *
     * @return the value
     */
    public long auctionId() {
        return Codec.getIntLE(buffer, offset + AUCTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * clearingFirm
     *
     * @return the value
     */
    public long clearingFirm() {
        return Codec.getIntLE(buffer, offset + CLEARING_FIRM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * optionalData
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView optionalData() {
        return optionalDataView.wrap(buffer, offset + OPTIONAL_DATA_OFFSET);
    }

    /**
     * routingFirmId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView routingFirmId() {
        return routingFirmIdView.wrap(buffer, offset + ROUTING_FIRM_ID_OFFSET);
    }

    /**
     * routingFirmId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long routingFirmIdRaw() {
        return (Codec.getIntBE(buffer, offset + ROUTING_FIRM_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * aiq
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView aiq() {
        return aiqView.wrap(buffer, offset + AIQ_OFFSET);
    }

    /**
     * aiq
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long aiqRaw() {
        return Codec.getUnsigned3BE(buffer, offset + AIQ_OFFSET);
    }

    /**
     * leavesQty
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntLE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * cumQty
     *
     * @return the value
     */
    public long cumQty() {
        return Codec.getIntLE(buffer, offset + CUM_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * lastQty
     *
     * @return the value
     */
    public long lastQty() {
        return Codec.getIntLE(buffer, offset + LAST_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * tradeLiquidityIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #tradeLiquidityIndicatorRaw()}
     */
    public TradeLiquidityIndicator tradeLiquidityIndicator() {
        return TradeLiquidityIndicator.get(tradeLiquidityIndicatorRaw());
    }

    /**
     * tradeLiquidityIndicator
     *
     * @return the value as it was sent
     */
    public byte tradeLiquidityIndicatorRaw() {
        return buffer.getByte(offset + TRADE_LIQUIDITY_INDICATOR_OFFSET);
    }

    /**
     * feeCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView feeCode() {
        return feeCodeView.wrap(buffer, offset + FEE_CODE_OFFSET);
    }

    /**
     * feeCode
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long feeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + FEE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * reasonCode
     *
     * @return the value, or null when the protocol declares none for {@link #reasonCodeOptionalRaw()}
     */
    public ReasonCodeOptional reasonCodeOptional() {
        return ReasonCodeOptional.get(reasonCodeOptionalRaw());
    }

    /**
     * reasonCode
     *
     * @return the value as it was sent
     */
    public short reasonCodeOptionalRaw() {
        return (short) (buffer.getByte(offset + REASON_CODE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * occId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView occId() {
        return occIdView.wrap(buffer, offset + OCC_ID_OFFSET);
    }

    /**
     * occId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long occIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + OCC_ID_OFFSET);
    }

    /**
     * contraClearingAccount
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraClearingAccount() {
        return contraClearingAccountView.wrap(buffer, offset + CONTRA_CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * contraClearingAccount
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contraClearingAccountRaw() {
        return (Codec.getIntBE(buffer, offset + CONTRA_CLEARING_ACCOUNT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * contraClearingFirm
     *
     * @return the value
     */
    public long contraClearingFirm() {
        return Codec.getIntLE(buffer, offset + CONTRA_CLEARING_FIRM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * contraMpid
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraMpid() {
        return contraMpidView.wrap(buffer, offset + CONTRA_MPID_OFFSET);
    }

    /**
     * contraMpid
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contraMpidRaw() {
        return (Codec.getIntBE(buffer, offset + CONTRA_MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * contraOpenClose
     *
     * @return the value, or null when the protocol declares none for {@link #contraOpenCloseRaw()}
     */
    public ContraOpenClose contraOpenClose() {
        return ContraOpenClose.get(contraOpenCloseRaw());
    }

    /**
     * contraOpenClose
     *
     * @return the value as it was sent
     */
    public byte contraOpenCloseRaw() {
        return buffer.getByte(offset + CONTRA_OPEN_CLOSE_OFFSET);
    }

    /**
     * contraCustomerOrFirm
     *
     * @return the value, or null when the protocol declares none for {@link #contraCustomerOrFirmRaw()}
     */
    public ContraCustomerOrFirm contraCustomerOrFirm() {
        return ContraCustomerOrFirm.get(contraCustomerOrFirmRaw());
    }

    /**
     * contraCustomerOrFirm
     *
     * @return the value as it was sent
     */
    public byte contraCustomerOrFirmRaw() {
        return buffer.getByte(offset + CONTRA_CUSTOMER_OR_FIRM_OFFSET);
    }

    /**
     * contraOccId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraOccId() {
        return contraOccIdView.wrap(buffer, offset + CONTRA_OCC_ID_OFFSET);
    }

    /**
     * contraOccId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contraOccIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + CONTRA_OCC_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("accountAccountOptional=").append(accountAccountOptional());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", marketParticipantId=").append(marketParticipantId());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", clearingAccountOptional=").append(clearingAccountOptional());
        CustomerOrFirm customerOrFirm = customerOrFirm();
        if (customerOrFirm == null) {
            builder.append(", customerOrFirm=").append(customerOrFirmRaw());
        }
        else {
            builder.append(", customerOrFirm=").append(customerOrFirm.name());
        }
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", lastPx=").append(lastPx());
        OpenClose openClose = openClose();
        if (openClose == null) {
            builder.append(", openClose=").append(openCloseRaw());
        }
        else {
            builder.append(", openClose=").append(openClose.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", targetPartyId=").append(targetPartyId());
        builder.append(", auctionId=").append(auctionId());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", optionalData=").append(optionalData());
        builder.append(", routingFirmId=").append(routingFirmId());
        builder.append(", aiq=").append(aiq());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", lastQty=").append(lastQty());
        TradeLiquidityIndicator tradeLiquidityIndicator = tradeLiquidityIndicator();
        if (tradeLiquidityIndicator == null) {
            builder.append(", tradeLiquidityIndicator=").append(tradeLiquidityIndicatorRaw());
        }
        else {
            builder.append(", tradeLiquidityIndicator=").append(tradeLiquidityIndicator.name());
        }
        builder.append(", feeCode=").append(feeCode());
        ReasonCodeOptional reasonCodeOptional = reasonCodeOptional();
        if (reasonCodeOptional == null) {
            builder.append(", reasonCodeOptional=").append(reasonCodeOptionalRaw());
        }
        else {
            builder.append(", reasonCodeOptional=").append(reasonCodeOptional.name());
        }
        builder.append(", occId=").append(occId());
        builder.append(", contraClearingAccount=").append(contraClearingAccount());
        builder.append(", contraClearingFirm=").append(contraClearingFirm());
        builder.append(", contraMpid=").append(contraMpid());
        ContraOpenClose contraOpenClose = contraOpenClose();
        if (contraOpenClose == null) {
            builder.append(", contraOpenClose=").append(contraOpenCloseRaw());
        }
        else {
            builder.append(", contraOpenClose=").append(contraOpenClose.name());
        }
        ContraCustomerOrFirm contraCustomerOrFirm = contraCustomerOrFirm();
        if (contraCustomerOrFirm == null) {
            builder.append(", contraCustomerOrFirm=").append(contraCustomerOrFirmRaw());
        }
        else {
            builder.append(", contraCustomerOrFirm=").append(contraCustomerOrFirm.name());
        }
        builder.append(", contraOccId=").append(contraOccId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
