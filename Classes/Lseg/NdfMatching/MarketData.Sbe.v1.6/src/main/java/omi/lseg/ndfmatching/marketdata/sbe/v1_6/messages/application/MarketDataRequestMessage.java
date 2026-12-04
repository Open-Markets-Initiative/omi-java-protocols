package omi.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.MdReqIdField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.SubscriptionRequestTypeSubscriptionRequestTypeEnumField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.structs.MarketDataRequestMessageMDEntryTypeGrpGroups;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.structs.MarketDataRequestMessageRelatedSymGrpGroups;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.types.Field;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.types.Message;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.types.PrintOptions;

/**
 * Represents the MarketDataRequestMessage message from the MarketData protocol.
 *
 * <p>MarketDataRequestMessage</p>
 */
public final class MarketDataRequestMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 25;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Market Data Request Message";

    /**
     * MDReqID
     */
    private final MdReqIdField mdReqId = new MdReqIdField();

    /**
     * SubscriptionRequestType
     */
    private final SubscriptionRequestTypeSubscriptionRequestTypeEnumField subscriptionRequestTypeSubscriptionRequestTypeEnum = new SubscriptionRequestTypeSubscriptionRequestTypeEnumField();

    /**
     * MDEntryTypeGrp Block
     */
    private final MarketDataRequestMessageMDEntryTypeGrpGroups marketDataRequestMessageMDEntryTypeGrpGroups = new MarketDataRequestMessageMDEntryTypeGrpGroups();

    /**
     * RelatedSymGrp Block
     */
    private final MarketDataRequestMessageRelatedSymGrpGroups marketDataRequestMessageRelatedSymGrpGroups = new MarketDataRequestMessageRelatedSymGrpGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(mdReqId, subscriptionRequestTypeSubscriptionRequestTypeEnum);

    private byte[] buffer;

    private boolean decoded;

    /**
     * MDReqID
     *
     * @return the MdReqId field
     */
    public MdReqIdField mdReqId() {
        return mdReqId;
    }

    /**
     * SubscriptionRequestType
     *
     * @return the SubscriptionRequestTypeSubscriptionRequestTypeEnum field
     */
    public SubscriptionRequestTypeSubscriptionRequestTypeEnumField subscriptionRequestTypeSubscriptionRequestTypeEnum() {
        return subscriptionRequestTypeSubscriptionRequestTypeEnum;
    }

    /**
     * MDEntryTypeGrp Block
     *
     * @return the MarketDataRequestMessageMDEntryTypeGrpGroups record
     */
    public MarketDataRequestMessageMDEntryTypeGrpGroups marketDataRequestMessageMDEntryTypeGrpGroups() {
        return marketDataRequestMessageMDEntryTypeGrpGroups;
    }

    /**
     * RelatedSymGrp Block
     *
     * @return the MarketDataRequestMessageRelatedSymGrpGroups record
     */
    public MarketDataRequestMessageRelatedSymGrpGroups marketDataRequestMessageRelatedSymGrpGroups() {
        return marketDataRequestMessageRelatedSymGrpGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + marketDataRequestMessageMDEntryTypeGrpGroups.byteLength() - MarketDataRequestMessageMDEntryTypeGrpGroups.MINIMUM_BYTE_LENGTH + marketDataRequestMessageRelatedSymGrpGroups.byteLength() - MarketDataRequestMessageRelatedSymGrpGroups.MINIMUM_BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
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

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!mdReqId.parse(data, cursor)) {
            return false;
        }
        cursor += MdReqIdField.BYTE_LENGTH;
        if (!subscriptionRequestTypeSubscriptionRequestTypeEnum.parse(data, cursor)) {
            return false;
        }
        cursor += SubscriptionRequestTypeSubscriptionRequestTypeEnumField.BYTE_LENGTH;
        if (!marketDataRequestMessageMDEntryTypeGrpGroups.parseFrom(data, cursor, end - 8)) {
            return false;
        }
        cursor += marketDataRequestMessageMDEntryTypeGrpGroups.byteLength();
        if (end - cursor < 8) {
            return false;
        }
        if (!marketDataRequestMessageRelatedSymGrpGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += marketDataRequestMessageRelatedSymGrpGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = mdReqId.encode(data, cursor);
        cursor = subscriptionRequestTypeSubscriptionRequestTypeEnum.encode(data, cursor);
        cursor = marketDataRequestMessageMDEntryTypeGrpGroups.encode(data, cursor);
        cursor = marketDataRequestMessageRelatedSymGrpGroups.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        marketDataRequestMessageMDEntryTypeGrpGroups.clear();
        marketDataRequestMessageRelatedSymGrpGroups.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        if (!marketDataRequestMessageMDEntryTypeGrpGroups.isRecognized()) {
            return false;
        }
        return marketDataRequestMessageRelatedSymGrpGroups.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!marketDataRequestMessageMDEntryTypeGrpGroups.isValid()) {
            return false;
        }
        if (!marketDataRequestMessageRelatedSymGrpGroups.isValid()) {
            return false;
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
        if (!mdReqId.isDecoded()) {
            return Optional.of(mdReqId);
        }
        if (!subscriptionRequestTypeSubscriptionRequestTypeEnum.isDecoded()) {
            return Optional.of(subscriptionRequestTypeSubscriptionRequestTypeEnum);
        }
        if (!marketDataRequestMessageMDEntryTypeGrpGroups.isDecoded()) {
            return marketDataRequestMessageMDEntryTypeGrpGroups.failedAt();
        }
        if (!marketDataRequestMessageRelatedSymGrpGroups.isDecoded()) {
            return marketDataRequestMessageRelatedSymGrpGroups.failedAt();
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
            case "MdReqId" -> Optional.of(mdReqId);
            case "SubscriptionRequestTypeSubscriptionRequestTypeEnum" -> Optional.of(subscriptionRequestTypeSubscriptionRequestTypeEnum);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MarketDataRequestMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(marketDataRequestMessageMDEntryTypeGrpGroups.diffFields(message.marketDataRequestMessageMDEntryTypeGrpGroups));
        changed.addAll(marketDataRequestMessageRelatedSymGrpGroups.diffFields(message.marketDataRequestMessageRelatedSymGrpGroups));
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            builder.append(", ");
            marketDataRequestMessageMDEntryTypeGrpGroups.toFormattedString(builder, options);
            builder.append(", ");
            marketDataRequestMessageRelatedSymGrpGroups.toFormattedString(builder, options);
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
        marketDataRequestMessageMDEntryTypeGrpGroups.toFormattedString(builder, nested);
        marketDataRequestMessageRelatedSymGrpGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof MarketDataRequestMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && marketDataRequestMessageMDEntryTypeGrpGroups.equals(message.marketDataRequestMessageMDEntryTypeGrpGroups) && marketDataRequestMessageRelatedSymGrpGroups.equals(message.marketDataRequestMessageRelatedSymGrpGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, marketDataRequestMessageMDEntryTypeGrpGroups, marketDataRequestMessageRelatedSymGrpGroups);
    }
}
