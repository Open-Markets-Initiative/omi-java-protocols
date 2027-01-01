package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.AccountTypeCross;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.AccountTypeOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.DeclarationStatus;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.Emm;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.GuaranteeFlagOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.OperationType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.PreMatchingType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.SideOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.TradingCapacityCross;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.TradingCapacityOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.TransactionPriceType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.TextView;

/**
 * Represents the DeclarationNoticeMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * DeclarationNoticeMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DeclarationNoticeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Declaration Notice Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 201;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 4;

    /**
     * Where {@link #clientOrderIdOptional()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OPTIONAL_OFFSET = 12;

    /**
     * Where {@link #declarationId()} starts, from the message's start.
     */
    public static final int DECLARATION_ID_OFFSET = 20;

    /**
     * Where {@link #declarationStatus()} starts, from the message's start.
     */
    public static final int DECLARATION_STATUS_OFFSET = 28;

    /**
     * Where {@link #operationType()} starts, from the message's start.
     */
    public static final int OPERATION_TYPE_OFFSET = 29;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 30;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 34;

    /**
     * Where {@link #enteringCounterparty()} starts, from the message's start.
     */
    public static final int ENTERING_COUNTERPARTY_OFFSET = 35;

    /**
     * Where {@link #sideOptional()} starts, from the message's start.
     */
    public static final int SIDE_OPTIONAL_OFFSET = 43;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 44;

    /**
     * Where {@link #priceOptional()} starts, from the message's start.
     */
    public static final int PRICE_OPTIONAL_OFFSET = 52;

    /**
     * Where {@link #preMatchingType()} starts, from the message's start.
     */
    public static final int PRE_MATCHING_TYPE_OFFSET = 60;

    /**
     * Where {@link #tradeTimeOptional()} starts, from the message's start.
     */
    public static final int TRADE_TIME_OPTIONAL_OFFSET = 61;

    /**
     * Where {@link #miCofSecondaryListing()} starts, from the message's start.
     */
    public static final int MI_COF_SECONDARY_LISTING_OFFSET = 69;

    /**
     * Where {@link #centralisationDate()} starts, from the message's start.
     */
    public static final int CENTRALISATION_DATE_OFFSET = 73;

    /**
     * Where {@link #clearingFirmId()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_ID_OFFSET = 83;

    /**
     * Where {@link #accountTypeOptional()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OPTIONAL_OFFSET = 91;

    /**
     * Where {@link #accountTypeCross()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_CROSS_OFFSET = 92;

    /**
     * Where {@link #tradingCapacityOptional()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OPTIONAL_OFFSET = 93;

    /**
     * Where {@link #tradingCapacityCross()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_CROSS_OFFSET = 94;

    /**
     * Where {@link #settlementFlagOptional()} starts, from the message's start.
     */
    public static final int SETTLEMENT_FLAG_OPTIONAL_OFFSET = 95;

    /**
     * Where {@link #settlementPeriodOptional()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PERIOD_OPTIONAL_OFFSET = 96;

    /**
     * Where {@link #guaranteeFlagOptional()} starts, from the message's start.
     */
    public static final int GUARANTEE_FLAG_OPTIONAL_OFFSET = 97;

    /**
     * Where {@link #transactionPriceType()} starts, from the message's start.
     */
    public static final int TRANSACTION_PRICE_TYPE_OFFSET = 98;

    /**
     * Where {@link #principalCode()} starts, from the message's start.
     */
    public static final int PRINCIPAL_CODE_OFFSET = 99;

    /**
     * Where {@link #principalCodeCross()} starts, from the message's start.
     */
    public static final int PRINCIPAL_CODE_CROSS_OFFSET = 107;

    /**
     * Where {@link #startTimeVwap()} starts, from the message's start.
     */
    public static final int START_TIME_VWAP_OFFSET = 115;

    /**
     * Where {@link #endTimeVwap()} starts, from the message's start.
     */
    public static final int END_TIME_VWAP_OFFSET = 119;

    /**
     * Where {@link #grossTradeAmount()} starts, from the message's start.
     */
    public static final int GROSS_TRADE_AMOUNT_OFFSET = 123;

    /**
     * Where {@link #accountNumber()} starts, from the message's start.
     */
    public static final int ACCOUNT_NUMBER_OFFSET = 131;

    /**
     * Where {@link #accountNumberCross()} starts, from the message's start.
     */
    public static final int ACCOUNT_NUMBER_CROSS_OFFSET = 143;

    /**
     * Where {@link #freeText()} starts, from the message's start.
     */
    public static final int FREE_TEXT_OFFSET = 155;

    /**
     * Where {@link #freeTextCross()} starts, from the message's start.
     */
    public static final int FREE_TEXT_CROSS_OFFSET = 173;

    /**
     * Where {@link #waiverIndicator()} starts, from the message's start.
     */
    public static final int WAIVER_INDICATOR_OFFSET = 191;

    /**
     * Where {@link #previousDayIndicator()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAY_INDICATOR_OFFSET = 192;

    /**
     * Where {@link #miscellaneousFeeAmount()} starts, from the message's start.
     */
    public static final int MISCELLANEOUS_FEE_AMOUNT_OFFSET = 193;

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
    public DeclarationNoticeMessage() {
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
     * msgSeqNum
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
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
     * clientOrderID
     *
     * @return the value
     */
    public long clientOrderIdOptional() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OPTIONAL_OFFSET);
    }

    /**
     * declarationID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long declarationId() {
        return Codec.getLongLE(buffer, offset + DECLARATION_ID_OFFSET);
    }

    /**
     * declarationStatus
     *
     * @return the value, or null when the protocol declares none for {@link #declarationStatusRaw()}
     */
    public DeclarationStatus declarationStatus() {
        return DeclarationStatus.get(declarationStatusRaw());
    }

    /**
     * declarationStatus
     *
     * @return the value as it was sent
     */
    public short declarationStatusRaw() {
        return (short) (buffer.getByte(offset + DECLARATION_STATUS_OFFSET) & 0xFF);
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
     * @return the value, or null when the protocol declares none for {@link #sideOptionalRaw()}
     */
    public SideOptional sideOptional() {
        return SideOptional.get(sideOptionalRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public short sideOptionalRaw() {
        return (short) (buffer.getByte(offset + SIDE_OPTIONAL_OFFSET) & 0xFF);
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
     * preMatchingType
     *
     * @return the value, or null when the protocol declares none for {@link #preMatchingTypeRaw()}
     */
    public PreMatchingType preMatchingType() {
        return PreMatchingType.get(preMatchingTypeRaw());
    }

    /**
     * preMatchingType
     *
     * @return the value as it was sent
     */
    public short preMatchingTypeRaw() {
        return (short) (buffer.getByte(offset + PRE_MATCHING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * tradeTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradeTimeOptional() {
        return Codec.getLongLE(buffer, offset + TRADE_TIME_OPTIONAL_OFFSET);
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
     * @return the value, or null when the protocol declares none for {@link #accountTypeOptionalRaw()}
     */
    public AccountTypeOptional accountTypeOptional() {
        return AccountTypeOptional.get(accountTypeOptionalRaw());
    }

    /**
     * accountType
     *
     * @return the value as it was sent
     */
    public short accountTypeOptionalRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_OPTIONAL_OFFSET) & 0xFF);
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
     * settlementFlag
     *
     * @return the value
     */
    public short settlementFlagOptional() {
        return (short) (buffer.getByte(offset + SETTLEMENT_FLAG_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * settlementPeriod
     *
     * @return the value
     */
    public short settlementPeriodOptional() {
        return (short) (buffer.getByte(offset + SETTLEMENT_PERIOD_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * guaranteeFlag
     *
     * @return the value, or null when the protocol declares none for {@link #guaranteeFlagOptionalRaw()}
     */
    public GuaranteeFlagOptional guaranteeFlagOptional() {
        return GuaranteeFlagOptional.get(guaranteeFlagOptionalRaw());
    }

    /**
     * guaranteeFlag
     *
     * @return the value as it was sent
     */
    public short guaranteeFlagOptionalRaw() {
        return (short) (buffer.getByte(offset + GUARANTEE_FLAG_OPTIONAL_OFFSET) & 0xFF);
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
     * WaiverIndicator_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte waiverIndicator() {
        return buffer.getByte(offset + WAIVER_INDICATOR_OFFSET);
    }

    /**
     * LRGS
     *
     * @return bit 0 of {@link #waiverIndicator()}
     */
    public boolean waiverIndicatorLrgs() {
        return (waiverIndicator() & 1L) != 0L;
    }

    /**
     * RFPT
     *
     * @return bit 1 of {@link #waiverIndicator()}
     */
    public boolean waiverIndicatorRfpt() {
        return ((waiverIndicator() >>> 1) & 1L) != 0L;
    }

    /**
     * NLIQ
     *
     * @return bit 2 of {@link #waiverIndicator()}
     */
    public boolean waiverIndicatorNliq() {
        return ((waiverIndicator() >>> 2) & 1L) != 0L;
    }

    /**
     * OILQ
     *
     * @return bit 3 of {@link #waiverIndicator()}
     */
    public boolean waiverIndicatorOilq() {
        return ((waiverIndicator() >>> 3) & 1L) != 0L;
    }

    /**
     * PRIC
     *
     * @return bit 4 of {@link #waiverIndicator()}
     */
    public boolean waiverIndicatorPric() {
        return ((waiverIndicator() >>> 4) & 1L) != 0L;
    }

    /**
     * SIZE
     *
     * @return bit 5 of {@link #waiverIndicator()}
     */
    public boolean waiverIndicatorSize() {
        return ((waiverIndicator() >>> 5) & 1L) != 0L;
    }

    /**
     * ILQD
     *
     * @return bit 6 of {@link #waiverIndicator()}
     */
    public boolean waiverIndicatorIlqd() {
        return ((waiverIndicator() >>> 6) & 1L) != 0L;
    }

    /**
     * OMF
     *
     * @return bit 7 of {@link #waiverIndicator()}
     */
    public boolean waiverIndicatorOmf() {
        return ((waiverIndicator() >>> 7) & 1L) != 0L;
    }

    /**
     * previousDayIndicator
     *
     * @return the value
     */
    public short previousDayIndicator() {
        return (short) (buffer.getByte(offset + PREVIOUS_DAY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * miscellaneousFeeAmount
     *
     * @return the value
     */
    public long miscellaneousFeeAmount() {
        return Codec.getLongLE(buffer, offset + MISCELLANEOUS_FEE_AMOUNT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", clientOrderIdOptional=").append(clientOrderIdOptional());
        builder.append(", declarationId=").append(Long.toUnsignedString(declarationId()));
        DeclarationStatus declarationStatus = declarationStatus();
        if (declarationStatus == null) {
            builder.append(", declarationStatus=").append(declarationStatusRaw());
        }
        else {
            builder.append(", declarationStatus=").append(declarationStatus.name());
        }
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
        SideOptional sideOptional = sideOptional();
        if (sideOptional == null) {
            builder.append(", sideOptional=").append(sideOptionalRaw());
        }
        else {
            builder.append(", sideOptional=").append(sideOptional.name());
        }
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", priceOptional=").append(priceOptional());
        PreMatchingType preMatchingType = preMatchingType();
        if (preMatchingType == null) {
            builder.append(", preMatchingType=").append(preMatchingTypeRaw());
        }
        else {
            builder.append(", preMatchingType=").append(preMatchingType.name());
        }
        builder.append(", tradeTimeOptional=").append(tradeTimeOptional());
        builder.append(", miCofSecondaryListing=").append(miCofSecondaryListing());
        builder.append(", centralisationDate=");
        Codec.appendText(builder, buffer, offset + CENTRALISATION_DATE_OFFSET, 10);
        builder.append(", clearingFirmId=").append(clearingFirmId());
        AccountTypeOptional accountTypeOptional = accountTypeOptional();
        if (accountTypeOptional == null) {
            builder.append(", accountTypeOptional=").append(accountTypeOptionalRaw());
        }
        else {
            builder.append(", accountTypeOptional=").append(accountTypeOptional.name());
        }
        AccountTypeCross accountTypeCross = accountTypeCross();
        if (accountTypeCross == null) {
            builder.append(", accountTypeCross=").append(accountTypeCrossRaw());
        }
        else {
            builder.append(", accountTypeCross=").append(accountTypeCross.name());
        }
        TradingCapacityOptional tradingCapacityOptional = tradingCapacityOptional();
        if (tradingCapacityOptional == null) {
            builder.append(", tradingCapacityOptional=").append(tradingCapacityOptionalRaw());
        }
        else {
            builder.append(", tradingCapacityOptional=").append(tradingCapacityOptional.name());
        }
        TradingCapacityCross tradingCapacityCross = tradingCapacityCross();
        if (tradingCapacityCross == null) {
            builder.append(", tradingCapacityCross=").append(tradingCapacityCrossRaw());
        }
        else {
            builder.append(", tradingCapacityCross=").append(tradingCapacityCross.name());
        }
        builder.append(", settlementFlagOptional=").append(settlementFlagOptional());
        builder.append(", settlementPeriodOptional=").append(settlementPeriodOptional());
        GuaranteeFlagOptional guaranteeFlagOptional = guaranteeFlagOptional();
        if (guaranteeFlagOptional == null) {
            builder.append(", guaranteeFlagOptional=").append(guaranteeFlagOptionalRaw());
        }
        else {
            builder.append(", guaranteeFlagOptional=").append(guaranteeFlagOptional.name());
        }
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
        builder.append(", waiverIndicator=").append(waiverIndicator());
        builder.append(", previousDayIndicator=").append(previousDayIndicator());
        builder.append(", miscellaneousFeeAmount=").append(miscellaneousFeeAmount());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
