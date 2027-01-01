package omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.BuyBrokerIdField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.BuyParticipantIdField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.IMktTypeField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.LFillNumberField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.LFillPriceField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.LFillQtyField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.LNewVolumeField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.RequestedByField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.ReverseLegSettlDateField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.SellBrokerIdField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.SellParticipantIdField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.TraderIdField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.structs.SecInfo;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Field;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Message;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.PrintOptions;

/**
 * Represents the TradeCancellationRequestedResponseMessage message from the OrderEntry protocol.
 *
 * <p>Sent as TRADE_CANCEL_OUT to acknowledge that the request reached the trading system</p>
 */
public final class TradeCancellationRequestedResponseMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 74;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Cancellation Requested Response Message";

    /**
     * Reverse leg settlement date of the contract
     */
    private final ReverseLegSettlDateField reverseLegSettlDate = new ReverseLegSettlDateField();

    /**
     * Trade number of the trade
     */
    private final LFillNumberField lFillNumber = new LFillNumberField();

    /**
     * Quantity of the trade
     */
    private final LFillQtyField lFillQty = new LFillQtyField();

    /**
     * Price of the trade
     */
    private final LFillPriceField lFillPrice = new LFillPriceField();

    /**
     * Market type of the trade
     */
    private final IMktTypeField iMktType = new IMktTypeField();

    /**
     * New volume of the trade
     */
    private final LNewVolumeField lNewVolume = new LNewVolumeField();

    /**
     * Participant of the buy side
     */
    private final BuyParticipantIdField buyParticipantId = new BuyParticipantIdField();

    /**
     * Participant of the sell side
     */
    private final SellParticipantIdField sellParticipantId = new SellParticipantIdField();

    /**
     * Broker of the buy side
     */
    private final BuyBrokerIdField buyBrokerId = new BuyBrokerIdField();

    /**
     * Broker of the sell side
     */
    private final SellBrokerIdField sellBrokerId = new SellBrokerIdField();

    /**
     * User ID
     */
    private final TraderIdField traderId = new TraderIdField();

    /**
     * Side requesting the trade cancellation
     */
    private final RequestedByField requestedBy = new RequestedByField();

    /**
     * SEC_INFO
     */
    private final SecInfo secInfo = new SecInfo();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(secInfo.fields(), List.<Field>of(reverseLegSettlDate), List.<Field>of(lFillNumber), List.<Field>of(lFillQty), List.<Field>of(lFillPrice), List.<Field>of(iMktType), List.<Field>of(lNewVolume), List.<Field>of(buyParticipantId), List.<Field>of(sellParticipantId), List.<Field>of(buyBrokerId), List.<Field>of(sellBrokerId), List.<Field>of(traderId), List.<Field>of(requestedBy)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Reverse leg settlement date of the contract
     *
     * @return the ReverseLegSettlDate field
     */
    public ReverseLegSettlDateField reverseLegSettlDate() {
        return reverseLegSettlDate;
    }

    /**
     * Trade number of the trade
     *
     * @return the LFillNumber field
     */
    public LFillNumberField lFillNumber() {
        return lFillNumber;
    }

    /**
     * Quantity of the trade
     *
     * @return the LFillQty field
     */
    public LFillQtyField lFillQty() {
        return lFillQty;
    }

    /**
     * Price of the trade
     *
     * @return the LFillPrice field
     */
    public LFillPriceField lFillPrice() {
        return lFillPrice;
    }

    /**
     * Market type of the trade
     *
     * @return the IMktType field
     */
    public IMktTypeField iMktType() {
        return iMktType;
    }

    /**
     * New volume of the trade
     *
     * @return the LNewVolume field
     */
    public LNewVolumeField lNewVolume() {
        return lNewVolume;
    }

    /**
     * Participant of the buy side
     *
     * @return the BuyParticipantId field
     */
    public BuyParticipantIdField buyParticipantId() {
        return buyParticipantId;
    }

    /**
     * Participant of the sell side
     *
     * @return the SellParticipantId field
     */
    public SellParticipantIdField sellParticipantId() {
        return sellParticipantId;
    }

    /**
     * Broker of the buy side
     *
     * @return the BuyBrokerId field
     */
    public BuyBrokerIdField buyBrokerId() {
        return buyBrokerId;
    }

    /**
     * Broker of the sell side
     *
     * @return the SellBrokerId field
     */
    public SellBrokerIdField sellBrokerId() {
        return sellBrokerId;
    }

    /**
     * User ID
     *
     * @return the TraderId field
     */
    public TraderIdField traderId() {
        return traderId;
    }

    /**
     * Side requesting the trade cancellation
     *
     * @return the RequestedBy field
     */
    public RequestedByField requestedBy() {
        return requestedBy;
    }

    /**
     * SEC_INFO
     *
     * @return the SecInfo record
     */
    public SecInfo secInfo() {
        return secInfo;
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
        if (!secInfo.parseFrom(data, cursor, end - 62)) {
            return false;
        }
        cursor += secInfo.byteLength();
        if (!reverseLegSettlDate.parse(data, cursor)) {
            return false;
        }
        cursor += ReverseLegSettlDateField.BYTE_LENGTH;
        if (!lFillNumber.parse(data, cursor)) {
            return false;
        }
        cursor += LFillNumberField.BYTE_LENGTH;
        if (!lFillQty.parse(data, cursor)) {
            return false;
        }
        cursor += LFillQtyField.BYTE_LENGTH;
        if (!lFillPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LFillPriceField.BYTE_LENGTH;
        if (!iMktType.parse(data, cursor)) {
            return false;
        }
        cursor += IMktTypeField.BYTE_LENGTH;
        if (!lNewVolume.parse(data, cursor)) {
            return false;
        }
        cursor += LNewVolumeField.BYTE_LENGTH;
        if (!buyParticipantId.parse(data, cursor)) {
            return false;
        }
        cursor += BuyParticipantIdField.BYTE_LENGTH;
        if (!sellParticipantId.parse(data, cursor)) {
            return false;
        }
        cursor += SellParticipantIdField.BYTE_LENGTH;
        if (!buyBrokerId.parse(data, cursor)) {
            return false;
        }
        cursor += BuyBrokerIdField.BYTE_LENGTH;
        if (!sellBrokerId.parse(data, cursor)) {
            return false;
        }
        cursor += SellBrokerIdField.BYTE_LENGTH;
        if (!traderId.parse(data, cursor)) {
            return false;
        }
        cursor += TraderIdField.BYTE_LENGTH;
        return requestedBy.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = secInfo.encode(data, cursor);
        cursor = reverseLegSettlDate.encode(data, cursor);
        cursor = lFillNumber.encode(data, cursor);
        cursor = lFillQty.encode(data, cursor);
        cursor = lFillPrice.encode(data, cursor);
        cursor = iMktType.encode(data, cursor);
        cursor = lNewVolume.encode(data, cursor);
        cursor = buyParticipantId.encode(data, cursor);
        cursor = sellParticipantId.encode(data, cursor);
        cursor = buyBrokerId.encode(data, cursor);
        cursor = sellBrokerId.encode(data, cursor);
        cursor = traderId.encode(data, cursor);
        cursor = requestedBy.encode(data, cursor);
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
        secInfo.clear();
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
            case "ReverseLegSettlDate" -> Optional.of(reverseLegSettlDate);
            case "LFillNumber" -> Optional.of(lFillNumber);
            case "LFillQty" -> Optional.of(lFillQty);
            case "LFillPrice" -> Optional.of(lFillPrice);
            case "IMktType" -> Optional.of(iMktType);
            case "LNewVolume" -> Optional.of(lNewVolume);
            case "BuyParticipantId" -> Optional.of(buyParticipantId);
            case "SellParticipantId" -> Optional.of(sellParticipantId);
            case "BuyBrokerId" -> Optional.of(buyBrokerId);
            case "SellBrokerId" -> Optional.of(sellBrokerId);
            case "TraderId" -> Optional.of(traderId);
            case "RequestedBy" -> Optional.of(requestedBy);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradeCancellationRequestedResponseMessage message)) {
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
        if (!(other instanceof TradeCancellationRequestedResponseMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
