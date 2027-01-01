package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.AccountType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.AccountTypeCross;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.Emm;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.GuaranteeFlag;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.OperationType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.Side;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.TradingCapacity;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.TradingCapacityCross;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.TransactionPriceType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.TextView;

/**
 * Represents the DeclarationEntryMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * DeclarationEntryMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DeclarationEntryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Declaration Entry Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 198;

    /**
     * Where {@link #clMsgSeqNum()} starts, from the message's start.
     */
    public static final int CL_MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 4;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 12;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 20;

    /**
     * Where {@link #operationType()} starts, from the message's start.
     */
    public static final int OPERATION_TYPE_OFFSET = 28;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 29;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 33;

    /**
     * Where {@link #enteringCounterparty()} starts, from the message's start.
     */
    public static final int ENTERING_COUNTERPARTY_OFFSET = 34;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 42;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 43;

    /**
     * Where {@link #priceOptional()} starts, from the message's start.
     */
    public static final int PRICE_OPTIONAL_OFFSET = 51;

    /**
     * Where {@link #executionWithinFirmShortCode()} starts, from the message's start.
     */
    public static final int EXECUTION_WITHIN_FIRM_SHORT_CODE_OFFSET = 59;

    /**
     * Where {@link #clientIdentificationShortcode()} starts, from the message's start.
     */
    public static final int CLIENT_IDENTIFICATION_SHORTCODE_OFFSET = 63;

    /**
     * Where {@link #miCofSecondaryListing()} starts, from the message's start.
     */
    public static final int MI_COF_SECONDARY_LISTING_OFFSET = 67;

    /**
     * Where {@link #centralisationDate()} starts, from the message's start.
     */
    public static final int CENTRALISATION_DATE_OFFSET = 71;

    /**
     * Where {@link #clearingFirmId()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_ID_OFFSET = 81;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 89;

    /**
     * Where {@link #accountTypeCross()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_CROSS_OFFSET = 90;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 91;

    /**
     * Where {@link #tradingCapacityCross()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_CROSS_OFFSET = 92;

    /**
     * Where {@link #settlementPeriod()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PERIOD_OFFSET = 93;

    /**
     * Where {@link #settlementFlag()} starts, from the message's start.
     */
    public static final int SETTLEMENT_FLAG_OFFSET = 94;

    /**
     * Where {@link #guaranteeFlag()} starts, from the message's start.
     */
    public static final int GUARANTEE_FLAG_OFFSET = 95;

    /**
     * Where {@link #mifidIndicators()} starts, from the message's start.
     */
    public static final int MIFID_INDICATORS_OFFSET = 96;

    /**
     * Where {@link #transactionPriceType()} starts, from the message's start.
     */
    public static final int TRANSACTION_PRICE_TYPE_OFFSET = 97;

    /**
     * Where {@link #principalCode()} starts, from the message's start.
     */
    public static final int PRINCIPAL_CODE_OFFSET = 98;

    /**
     * Where {@link #principalCodeCross()} starts, from the message's start.
     */
    public static final int PRINCIPAL_CODE_CROSS_OFFSET = 106;

    /**
     * Where {@link #startTimeVwap()} starts, from the message's start.
     */
    public static final int START_TIME_VWAP_OFFSET = 114;

    /**
     * Where {@link #endTimeVwap()} starts, from the message's start.
     */
    public static final int END_TIME_VWAP_OFFSET = 118;

    /**
     * Where {@link #grossTradeAmount()} starts, from the message's start.
     */
    public static final int GROSS_TRADE_AMOUNT_OFFSET = 122;

    /**
     * Where {@link #accountNumber()} starts, from the message's start.
     */
    public static final int ACCOUNT_NUMBER_OFFSET = 130;

    /**
     * Where {@link #accountNumberCross()} starts, from the message's start.
     */
    public static final int ACCOUNT_NUMBER_CROSS_OFFSET = 142;

    /**
     * Where {@link #freeText()} starts, from the message's start.
     */
    public static final int FREE_TEXT_OFFSET = 154;

    /**
     * Where {@link #freeTextCross()} starts, from the message's start.
     */
    public static final int FREE_TEXT_CROSS_OFFSET = 172;

    /**
     * Where {@link #investmentDecisionWFirmShortCode()} starts, from the message's start.
     */
    public static final int INVESTMENT_DECISION_W_FIRM_SHORT_CODE_OFFSET = 190;

    /**
     * Where {@link #clientIdentificationShortCodeCross()} starts, from the message's start.
     */
    public static final int CLIENT_IDENTIFICATION_SHORT_CODE_CROSS_OFFSET = 194;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView enteringCounterpartyView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView miCofSecondaryListingView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingFirmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView principalCodeView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView principalCodeCrossView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView accountNumberView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView accountNumberCrossView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView freeTextView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView freeTextCrossView = new TextView(18, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DeclarationEntryMessage() {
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
     * clMsgSeqNum
     *
     * @return the value
     */
    public long clMsgSeqNum() {
        return Codec.getIntLE(buffer, offset + CL_MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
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
     * sendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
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
     * operationType
     *
     * @return the value, or null when the protocol declares none for {@link #operationTypeRaw()}
     */
    public OperationType operationType() {
        return OperationType.get(operationTypeRaw());
    }

    /**
     * operationType
     *
     * @return the value as it was sent
     */
    public short operationTypeRaw() {
        return (short) (buffer.getByte(offset + OPERATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * eMM
     *
     * @return the value, or null when the protocol declares none for {@link #emmRaw()}
     */
    public Emm emm() {
        return Emm.get(emmRaw());
    }

    /**
     * eMM
     *
     * @return the value as it was sent
     */
    public short emmRaw() {
        return (short) (buffer.getByte(offset + EMM_OFFSET) & 0xFF);
    }

    /**
     * enteringCounterparty
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView enteringCounterparty() {
        return enteringCounterpartyView.wrap(buffer, offset + ENTERING_COUNTERPARTY_OFFSET);
    }

    /**
     * enteringCounterparty
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long enteringCounterpartyRaw() {
        return Codec.getLongBE(buffer, offset + ENTERING_COUNTERPARTY_OFFSET);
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
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongLE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * price
     *
     * @return the value
     */
    public long priceOptional() {
        return Codec.getLongLE(buffer, offset + PRICE_OPTIONAL_OFFSET);
    }

    /**
     * executionWithinFirmShortCode
     *
     * @return the value
     */
    public int executionWithinFirmShortCode() {
        return Codec.getIntLE(buffer, offset + EXECUTION_WITHIN_FIRM_SHORT_CODE_OFFSET);
    }

    /**
     * clientIdentificationShortcode
     *
     * @return the value
     */
    public int clientIdentificationShortcode() {
        return Codec.getIntLE(buffer, offset + CLIENT_IDENTIFICATION_SHORTCODE_OFFSET);
    }

    /**
     * mICofSecondaryListing
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView miCofSecondaryListing() {
        return miCofSecondaryListingView.wrap(buffer, offset + MI_COF_SECONDARY_LISTING_OFFSET);
    }

    /**
     * mICofSecondaryListing
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long miCofSecondaryListingRaw() {
        return (Codec.getIntBE(buffer, offset + MI_COF_SECONDARY_LISTING_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * centralisationDate
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long centralisationDate() {
        return Codec.getClock(buffer, offset + CENTRALISATION_DATE_OFFSET, 10, "yyyy-oo-dd");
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
     * accountTypeCross
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeCrossRaw()}
     */
    public AccountTypeCross accountTypeCross() {
        return AccountTypeCross.get(accountTypeCrossRaw());
    }

    /**
     * accountTypeCross
     *
     * @return the value as it was sent
     */
    public short accountTypeCrossRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_CROSS_OFFSET) & 0xFF);
    }

    /**
     * tradingCapacity
     *
     * @return the value, or null when the protocol declares none for {@link #tradingCapacityRaw()}
     */
    public TradingCapacity tradingCapacity() {
        return TradingCapacity.get(tradingCapacityRaw());
    }

    /**
     * tradingCapacity
     *
     * @return the value as it was sent
     */
    public short tradingCapacityRaw() {
        return (short) (buffer.getByte(offset + TRADING_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * tradingCapacityCross
     *
     * @return the value, or null when the protocol declares none for {@link #tradingCapacityCrossRaw()}
     */
    public TradingCapacityCross tradingCapacityCross() {
        return TradingCapacityCross.get(tradingCapacityCrossRaw());
    }

    /**
     * tradingCapacityCross
     *
     * @return the value as it was sent
     */
    public short tradingCapacityCrossRaw() {
        return (short) (buffer.getByte(offset + TRADING_CAPACITY_CROSS_OFFSET) & 0xFF);
    }

    /**
     * settlementPeriod
     *
     * @return the value
     */
    public short settlementPeriod() {
        return (short) (buffer.getByte(offset + SETTLEMENT_PERIOD_OFFSET) & 0xFF);
    }

    /**
     * settlementFlag
     *
     * @return the value
     */
    public short settlementFlag() {
        return (short) (buffer.getByte(offset + SETTLEMENT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * guaranteeFlag
     *
     * @return the value, or null when the protocol declares none for {@link #guaranteeFlagRaw()}
     */
    public GuaranteeFlag guaranteeFlag() {
        return GuaranteeFlag.get(guaranteeFlagRaw());
    }

    /**
     * guaranteeFlag
     *
     * @return the value as it was sent
     */
    public short guaranteeFlagRaw() {
        return (short) (buffer.getByte(offset + GUARANTEE_FLAG_OFFSET) & 0xFF);
    }

    /**
     * MiFIDIndicators_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte mifidIndicators() {
        return buffer.getByte(offset + MIFID_INDICATORS_OFFSET);
    }

    /**
     * DEAIndicator
     *
     * @return bit 0 of {@link #mifidIndicators()}
     */
    public boolean mifidIndicatorsDeaIndicator() {
        return (mifidIndicators() & 1L) != 0L;
    }

    /**
     * InvestmentAlgoIndicator
     *
     * @return bit 1 of {@link #mifidIndicators()}
     */
    public boolean mifidIndicatorsInvestmentAlgoIndicator() {
        return ((mifidIndicators() >>> 1) & 1L) != 0L;
    }

    /**
     * ExecutionAlgoIndicator
     *
     * @return bit 2 of {@link #mifidIndicators()}
     */
    public boolean mifidIndicatorsExecutionAlgoIndicator() {
        return ((mifidIndicators() >>> 2) & 1L) != 0L;
    }

    /**
     * CommodityDerivativeIndicator
     *
     * @return bit 3 of {@link #mifidIndicators()}
     */
    public boolean mifidIndicatorsCommodityDerivativeIndicator() {
        return ((mifidIndicators() >>> 3) & 1L) != 0L;
    }

    /**
     * DeferralIndicator
     *
     * @return bit 4 of {@link #mifidIndicators()}
     */
    public boolean mifidIndicatorsDeferralIndicator() {
        return ((mifidIndicators() >>> 4) & 1L) != 0L;
    }

    /**
     * 3 reserved bits
     *
     * @return bits 5 through 7 of {@link #mifidIndicators()}
     */
    public int mifidIndicatorsReserved6To() {
        return (int) ((mifidIndicators() >>> 5) & 0x7L);
    }

    /**
     * transactionPriceType
     *
     * @return the value, or null when the protocol declares none for {@link #transactionPriceTypeRaw()}
     */
    public TransactionPriceType transactionPriceType() {
        return TransactionPriceType.get(transactionPriceTypeRaw());
    }

    /**
     * transactionPriceType
     *
     * @return the value as it was sent
     */
    public short transactionPriceTypeRaw() {
        return (short) (buffer.getByte(offset + TRANSACTION_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * principalCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView principalCode() {
        return principalCodeView.wrap(buffer, offset + PRINCIPAL_CODE_OFFSET);
    }

    /**
     * principalCode
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long principalCodeRaw() {
        return Codec.getLongBE(buffer, offset + PRINCIPAL_CODE_OFFSET);
    }

    /**
     * principalCodeCross
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView principalCodeCross() {
        return principalCodeCrossView.wrap(buffer, offset + PRINCIPAL_CODE_CROSS_OFFSET);
    }

    /**
     * principalCodeCross
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long principalCodeCrossRaw() {
        return Codec.getLongBE(buffer, offset + PRINCIPAL_CODE_CROSS_OFFSET);
    }

    /**
     * startTimeVwap
     *
     * @return the value
     */
    public long startTimeVwap() {
        return Codec.getIntLE(buffer, offset + START_TIME_VWAP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * endTimeVwap
     *
     * @return the value
     */
    public long endTimeVwap() {
        return Codec.getIntLE(buffer, offset + END_TIME_VWAP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * grossTradeAmount
     *
     * @return the value
     */
    public long grossTradeAmount() {
        return Codec.getLongLE(buffer, offset + GROSS_TRADE_AMOUNT_OFFSET);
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
     * accountNumberCross
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountNumberCross() {
        return accountNumberCrossView.wrap(buffer, offset + ACCOUNT_NUMBER_CROSS_OFFSET);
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
     * freeTextCross
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeTextCross() {
        return freeTextCrossView.wrap(buffer, offset + FREE_TEXT_CROSS_OFFSET);
    }

    /**
     * investmentDecisionWFirmShortCode
     *
     * @return the value
     */
    public int investmentDecisionWFirmShortCode() {
        return Codec.getIntLE(buffer, offset + INVESTMENT_DECISION_W_FIRM_SHORT_CODE_OFFSET);
    }

    /**
     * clientIdentificationShortCodeCross
     *
     * @return the value
     */
    public int clientIdentificationShortCodeCross() {
        return Codec.getIntLE(buffer, offset + CLIENT_IDENTIFICATION_SHORT_CODE_CROSS_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clMsgSeqNum=").append(clMsgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", clientOrderId=").append(clientOrderId());
        OperationType operationType = operationType();
        if (operationType == null) {
            builder.append(", operationType=").append(operationTypeRaw());
        }
        else {
            builder.append(", operationType=").append(operationType.name());
        }
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", enteringCounterparty=").append(enteringCounterparty());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", priceOptional=").append(priceOptional());
        builder.append(", executionWithinFirmShortCode=").append(executionWithinFirmShortCode());
        builder.append(", clientIdentificationShortcode=").append(clientIdentificationShortcode());
        builder.append(", miCofSecondaryListing=").append(miCofSecondaryListing());
        builder.append(", centralisationDate=");
        Codec.appendText(builder, buffer, offset + CENTRALISATION_DATE_OFFSET, 10);
        builder.append(", clearingFirmId=").append(clearingFirmId());
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        AccountTypeCross accountTypeCross = accountTypeCross();
        if (accountTypeCross == null) {
            builder.append(", accountTypeCross=").append(accountTypeCrossRaw());
        }
        else {
            builder.append(", accountTypeCross=").append(accountTypeCross.name());
        }
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        TradingCapacityCross tradingCapacityCross = tradingCapacityCross();
        if (tradingCapacityCross == null) {
            builder.append(", tradingCapacityCross=").append(tradingCapacityCrossRaw());
        }
        else {
            builder.append(", tradingCapacityCross=").append(tradingCapacityCross.name());
        }
        builder.append(", settlementPeriod=").append(settlementPeriod());
        builder.append(", settlementFlag=").append(settlementFlag());
        GuaranteeFlag guaranteeFlag = guaranteeFlag();
        if (guaranteeFlag == null) {
            builder.append(", guaranteeFlag=").append(guaranteeFlagRaw());
        }
        else {
            builder.append(", guaranteeFlag=").append(guaranteeFlag.name());
        }
        builder.append(", mifidIndicators=").append(mifidIndicators());
        TransactionPriceType transactionPriceType = transactionPriceType();
        if (transactionPriceType == null) {
            builder.append(", transactionPriceType=").append(transactionPriceTypeRaw());
        }
        else {
            builder.append(", transactionPriceType=").append(transactionPriceType.name());
        }
        builder.append(", principalCode=").append(principalCode());
        builder.append(", principalCodeCross=").append(principalCodeCross());
        builder.append(", startTimeVwap=").append(startTimeVwap());
        builder.append(", endTimeVwap=").append(endTimeVwap());
        builder.append(", grossTradeAmount=").append(grossTradeAmount());
        builder.append(", accountNumber=").append(accountNumber());
        builder.append(", accountNumberCross=").append(accountNumberCross());
        builder.append(", freeText=").append(freeText());
        builder.append(", freeTextCross=").append(freeTextCross());
        builder.append(", investmentDecisionWFirmShortCode=").append(investmentDecisionWFirmShortCode());
        builder.append(", clientIdentificationShortCodeCross=").append(clientIdentificationShortCodeCross());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
