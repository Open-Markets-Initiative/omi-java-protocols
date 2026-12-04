package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.AccumulatedTradingQuantityField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.AccumulatedTradingValueField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.BuyingVolumeBlockTradingInOffHoursSessionField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.BuyingVolumeOpenSinglePriceSessionField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.BuyingVolumeRegularSessionField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.MarketParticipantNumberField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.TrearsuryStockTradingMethodTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.TreasuryStockApplicationDateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.TreasuryStockAskBidTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.TreasuryStockReportIdField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.TreasuryStockTradingEndDateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.TreasuryStockTradingStartDateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.PrintOptions;

/**
 * Represents the SecuritiesTreasuryStocksBatchMessage message from the EquityDerivatives protocol.
 *
 * <p>Treasury Stocks Batch reference data.</p>
 */
public final class SecuritiesTreasuryStocksBatchMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 130;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Securities Treasury Stocks Batch Message";

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * 0: N/A N: Treasury Stock_direct_general S: Treasury Stock_direct_stock options 1 - 99999 Treasury Stock_Trust(report sequence number).
     */
    private final TreasuryStockReportIdField treasuryStockReportId = new TreasuryStockReportIdField();

    /**
     * Ask/Bid_Type Code 1. Ask 2. Bid 3. Ask + Bid.
     */
    private final TreasuryStockAskBidTypeCodeField treasuryStockAskBidTypeCode = new TreasuryStockAskBidTypeCodeField();

    /**
     * A date to submit a bid price for treasury stock.
     */
    private final TreasuryStockApplicationDateField treasuryStockApplicationDate = new TreasuryStockApplicationDateField();

    /**
     * Start date of buying treasury stock.
     */
    private final TreasuryStockTradingStartDateField treasuryStockTradingStartDate = new TreasuryStockTradingStartDateField();

    /**
     * End date of buying treasury stock.
     */
    private final TreasuryStockTradingEndDateField treasuryStockTradingEndDate = new TreasuryStockTradingEndDateField();

    /**
     * Trading Method Type Code 0: N/A 1: Treasury Stocks in General 2: Treasury Stocks including Bank of Korea 3.Treasury Stocks including Government *2,3: The trade is only available with block trading in .
     */
    private final TrearsuryStockTradingMethodTypeCodeField trearsuryStockTradingMethodTypeCode = new TrearsuryStockTradingMethodTypeCodeField();

    /**
     * A number given to each market participants. If a participant is a member of more than two exchanges, different numbers to be given by exchanges.
     */
    private final MarketParticipantNumberField marketParticipantNumber = new MarketParticipantNumberField();

    /**
     * An amount of treasury stock that a company plans to buy during the opening single price session.
     */
    private final BuyingVolumeOpenSinglePriceSessionField buyingVolumeOpenSinglePriceSession = new BuyingVolumeOpenSinglePriceSessionField();

    /**
     * An amount of treasury stock that a company plans to buy during the regular session.
     */
    private final BuyingVolumeRegularSessionField buyingVolumeRegularSession = new BuyingVolumeRegularSessionField();

    /**
     * An amount of treasury stock that a company plans to buy during off-hours session.
     */
    private final BuyingVolumeBlockTradingInOffHoursSessionField buyingVolumeBlockTradingInOffHoursSession = new BuyingVolumeBlockTradingInOffHoursSessionField();

    /**
     * Accumulated trading quantity of treasury stock.
     */
    private final AccumulatedTradingQuantityField accumulatedTradingQuantity = new AccumulatedTradingQuantityField();

    /**
     * Accumulated trading value of treasury stock.
     */
    private final AccumulatedTradingValueField accumulatedTradingValue = new AccumulatedTradingValueField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, isinCode, treasuryStockReportId, treasuryStockAskBidTypeCode, treasuryStockApplicationDate, treasuryStockTradingStartDate, treasuryStockTradingEndDate, trearsuryStockTradingMethodTypeCode, marketParticipantNumber, buyingVolumeOpenSinglePriceSession, buyingVolumeRegularSession, buyingVolumeBlockTradingInOffHoursSession, accumulatedTradingQuantity, accumulatedTradingValue, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the MessageSequenceNumber field
     */
    public MessageSequenceNumberField messageSequenceNumber() {
        return messageSequenceNumber;
    }

    /**
     * ISIN Code.
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * 0: N/A N: Treasury Stock_direct_general S: Treasury Stock_direct_stock options 1 - 99999 Treasury Stock_Trust(report sequence number).
     *
     * @return the TreasuryStockReportId field
     */
    public TreasuryStockReportIdField treasuryStockReportId() {
        return treasuryStockReportId;
    }

    /**
     * Ask/Bid_Type Code 1. Ask 2. Bid 3. Ask + Bid.
     *
     * @return the TreasuryStockAskBidTypeCode field
     */
    public TreasuryStockAskBidTypeCodeField treasuryStockAskBidTypeCode() {
        return treasuryStockAskBidTypeCode;
    }

    /**
     * A date to submit a bid price for treasury stock.
     *
     * @return the TreasuryStockApplicationDate field
     */
    public TreasuryStockApplicationDateField treasuryStockApplicationDate() {
        return treasuryStockApplicationDate;
    }

    /**
     * Start date of buying treasury stock.
     *
     * @return the TreasuryStockTradingStartDate field
     */
    public TreasuryStockTradingStartDateField treasuryStockTradingStartDate() {
        return treasuryStockTradingStartDate;
    }

    /**
     * End date of buying treasury stock.
     *
     * @return the TreasuryStockTradingEndDate field
     */
    public TreasuryStockTradingEndDateField treasuryStockTradingEndDate() {
        return treasuryStockTradingEndDate;
    }

    /**
     * Trading Method Type Code 0: N/A 1: Treasury Stocks in General 2: Treasury Stocks including Bank of Korea 3.Treasury Stocks including Government *2,3: The trade is only available with block trading in .
     *
     * @return the TrearsuryStockTradingMethodTypeCode field
     */
    public TrearsuryStockTradingMethodTypeCodeField trearsuryStockTradingMethodTypeCode() {
        return trearsuryStockTradingMethodTypeCode;
    }

    /**
     * A number given to each market participants. If a participant is a member of more than two exchanges, different numbers to be given by exchanges.
     *
     * @return the MarketParticipantNumber field
     */
    public MarketParticipantNumberField marketParticipantNumber() {
        return marketParticipantNumber;
    }

    /**
     * An amount of treasury stock that a company plans to buy during the opening single price session.
     *
     * @return the BuyingVolumeOpenSinglePriceSession field
     */
    public BuyingVolumeOpenSinglePriceSessionField buyingVolumeOpenSinglePriceSession() {
        return buyingVolumeOpenSinglePriceSession;
    }

    /**
     * An amount of treasury stock that a company plans to buy during the regular session.
     *
     * @return the BuyingVolumeRegularSession field
     */
    public BuyingVolumeRegularSessionField buyingVolumeRegularSession() {
        return buyingVolumeRegularSession;
    }

    /**
     * An amount of treasury stock that a company plans to buy during off-hours session.
     *
     * @return the BuyingVolumeBlockTradingInOffHoursSession field
     */
    public BuyingVolumeBlockTradingInOffHoursSessionField buyingVolumeBlockTradingInOffHoursSession() {
        return buyingVolumeBlockTradingInOffHoursSession;
    }

    /**
     * Accumulated trading quantity of treasury stock.
     *
     * @return the AccumulatedTradingQuantity field
     */
    public AccumulatedTradingQuantityField accumulatedTradingQuantity() {
        return accumulatedTradingQuantity;
    }

    /**
     * Accumulated trading value of treasury stock.
     *
     * @return the AccumulatedTradingValue field
     */
    public AccumulatedTradingValueField accumulatedTradingValue() {
        return accumulatedTradingValue;
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!messageSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MessageSequenceNumberField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!treasuryStockReportId.parse(data, cursor)) {
            return false;
        }
        cursor += TreasuryStockReportIdField.BYTE_LENGTH;
        if (!treasuryStockAskBidTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += TreasuryStockAskBidTypeCodeField.BYTE_LENGTH;
        if (!treasuryStockApplicationDate.parse(data, cursor)) {
            return false;
        }
        cursor += TreasuryStockApplicationDateField.BYTE_LENGTH;
        if (!treasuryStockTradingStartDate.parse(data, cursor)) {
            return false;
        }
        cursor += TreasuryStockTradingStartDateField.BYTE_LENGTH;
        if (!treasuryStockTradingEndDate.parse(data, cursor)) {
            return false;
        }
        cursor += TreasuryStockTradingEndDateField.BYTE_LENGTH;
        if (!trearsuryStockTradingMethodTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += TrearsuryStockTradingMethodTypeCodeField.BYTE_LENGTH;
        if (!marketParticipantNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MarketParticipantNumberField.BYTE_LENGTH;
        if (!buyingVolumeOpenSinglePriceSession.parse(data, cursor)) {
            return false;
        }
        cursor += BuyingVolumeOpenSinglePriceSessionField.BYTE_LENGTH;
        if (!buyingVolumeRegularSession.parse(data, cursor)) {
            return false;
        }
        cursor += BuyingVolumeRegularSessionField.BYTE_LENGTH;
        if (!buyingVolumeBlockTradingInOffHoursSession.parse(data, cursor)) {
            return false;
        }
        cursor += BuyingVolumeBlockTradingInOffHoursSessionField.BYTE_LENGTH;
        if (!accumulatedTradingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedTradingQuantityField.BYTE_LENGTH;
        if (!accumulatedTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedTradingValueField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = treasuryStockReportId.encode(data, cursor);
        cursor = treasuryStockAskBidTypeCode.encode(data, cursor);
        cursor = treasuryStockApplicationDate.encode(data, cursor);
        cursor = treasuryStockTradingStartDate.encode(data, cursor);
        cursor = treasuryStockTradingEndDate.encode(data, cursor);
        cursor = trearsuryStockTradingMethodTypeCode.encode(data, cursor);
        cursor = marketParticipantNumber.encode(data, cursor);
        cursor = buyingVolumeOpenSinglePriceSession.encode(data, cursor);
        cursor = buyingVolumeRegularSession.encode(data, cursor);
        cursor = buyingVolumeBlockTradingInOffHoursSession.encode(data, cursor);
        cursor = accumulatedTradingQuantity.encode(data, cursor);
        cursor = accumulatedTradingValue.encode(data, cursor);
        cursor = endKeyword.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "MessageSequenceNumber" -> Optional.of(messageSequenceNumber);
            case "IsinCode" -> Optional.of(isinCode);
            case "TreasuryStockReportId" -> Optional.of(treasuryStockReportId);
            case "TreasuryStockAskBidTypeCode" -> Optional.of(treasuryStockAskBidTypeCode);
            case "TreasuryStockApplicationDate" -> Optional.of(treasuryStockApplicationDate);
            case "TreasuryStockTradingStartDate" -> Optional.of(treasuryStockTradingStartDate);
            case "TreasuryStockTradingEndDate" -> Optional.of(treasuryStockTradingEndDate);
            case "TrearsuryStockTradingMethodTypeCode" -> Optional.of(trearsuryStockTradingMethodTypeCode);
            case "MarketParticipantNumber" -> Optional.of(marketParticipantNumber);
            case "BuyingVolumeOpenSinglePriceSession" -> Optional.of(buyingVolumeOpenSinglePriceSession);
            case "BuyingVolumeRegularSession" -> Optional.of(buyingVolumeRegularSession);
            case "BuyingVolumeBlockTradingInOffHoursSession" -> Optional.of(buyingVolumeBlockTradingInOffHoursSession);
            case "AccumulatedTradingQuantity" -> Optional.of(accumulatedTradingQuantity);
            case "AccumulatedTradingValue" -> Optional.of(accumulatedTradingValue);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecuritiesTreasuryStocksBatchMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecuritiesTreasuryStocksBatchMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
