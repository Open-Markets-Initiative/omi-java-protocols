package omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.fields.AuctionMarketStatusField;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.fields.CallAuction1MarketStatusField;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.fields.CallAuction2MarketStatusField;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.fields.LastUpdateParticipantTimeField;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.fields.LastUpdateSecurityTimeField;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.fields.NormalMarketStatusField;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.fields.OddLotMarketStatusField;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.fields.RequestForOpenOrdersField;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.fields.SpotMarketStatusField;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.Field;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.Message;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.PrintOptions;

/**
 * Represents the UpdateLocalDatabaseRequestMessage message from the OrderEntry protocol.
 *
 * <p>Sent as UPDATE_LOCALDB_IN</p>
 */
public final class UpdateLocalDatabaseRequestMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Update Local Database Request Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 9, 1 };

    /**
     * This field should contain the time when the security information was last updated
     */
    private final LastUpdateSecurityTimeField lastUpdateSecurityTime = new LastUpdateSecurityTimeField();

    /**
     * Last Update Participant Time
     */
    private final LastUpdateParticipantTimeField lastUpdateParticipantTime = new LastUpdateParticipantTimeField();

    /**
     * This field should be set to ‘G’ if GTC and GTD orders are to be downloaded
     */
    private final RequestForOpenOrdersField requestForOpenOrders = new RequestForOpenOrdersField();

    /**
     * This field should contain the latest Normal Market status available at TWS
     */
    private final NormalMarketStatusField normalMarketStatus = new NormalMarketStatusField();

    /**
     * This field should contain the latest Odd Lot Market status available at TWS
     */
    private final OddLotMarketStatusField oddLotMarketStatus = new OddLotMarketStatusField();

    /**
     * This field should contain the latest Spot Market status available at TWS
     */
    private final SpotMarketStatusField spotMarketStatus = new SpotMarketStatusField();

    /**
     * This field should contain the latest Auction Market status available at TWS
     */
    private final AuctionMarketStatusField auctionMarketStatus = new AuctionMarketStatusField();

    /**
     * Call Auction1 Market Status
     */
    private final CallAuction1MarketStatusField callAuction1MarketStatus = new CallAuction1MarketStatusField();

    /**
     * Call Auction2 Market Status
     */
    private final CallAuction2MarketStatusField callAuction2MarketStatus = new CallAuction2MarketStatusField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(lastUpdateSecurityTime, lastUpdateParticipantTime, requestForOpenOrders, normalMarketStatus, oddLotMarketStatus, spotMarketStatus, auctionMarketStatus, callAuction1MarketStatus, callAuction2MarketStatus);

    private byte[] buffer;

    private boolean decoded;

    /**
     * This field should contain the time when the security information was last updated
     *
     * @return the LastUpdateSecurityTime field
     */
    public LastUpdateSecurityTimeField lastUpdateSecurityTime() {
        return lastUpdateSecurityTime;
    }

    /**
     * Last Update Participant Time
     *
     * @return the LastUpdateParticipantTime field
     */
    public LastUpdateParticipantTimeField lastUpdateParticipantTime() {
        return lastUpdateParticipantTime;
    }

    /**
     * This field should be set to ‘G’ if GTC and GTD orders are to be downloaded
     *
     * @return the RequestForOpenOrders field
     */
    public RequestForOpenOrdersField requestForOpenOrders() {
        return requestForOpenOrders;
    }

    /**
     * This field should contain the latest Normal Market status available at TWS
     *
     * @return the NormalMarketStatus field
     */
    public NormalMarketStatusField normalMarketStatus() {
        return normalMarketStatus;
    }

    /**
     * This field should contain the latest Odd Lot Market status available at TWS
     *
     * @return the OddLotMarketStatus field
     */
    public OddLotMarketStatusField oddLotMarketStatus() {
        return oddLotMarketStatus;
    }

    /**
     * This field should contain the latest Spot Market status available at TWS
     *
     * @return the SpotMarketStatus field
     */
    public SpotMarketStatusField spotMarketStatus() {
        return spotMarketStatus;
    }

    /**
     * This field should contain the latest Auction Market status available at TWS
     *
     * @return the AuctionMarketStatus field
     */
    public AuctionMarketStatusField auctionMarketStatus() {
        return auctionMarketStatus;
    }

    /**
     * Call Auction1 Market Status
     *
     * @return the CallAuction1MarketStatus field
     */
    public CallAuction1MarketStatusField callAuction1MarketStatus() {
        return callAuction1MarketStatus;
    }

    /**
     * Call Auction2 Market Status
     *
     * @return the CallAuction2MarketStatus field
     */
    public CallAuction2MarketStatusField callAuction2MarketStatus() {
        return callAuction2MarketStatus;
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
        return PADDING.clone();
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
        if (!lastUpdateSecurityTime.parse(data, cursor)) {
            return false;
        }
        cursor += LastUpdateSecurityTimeField.BYTE_LENGTH;
        if (!lastUpdateParticipantTime.parse(data, cursor)) {
            return false;
        }
        cursor += LastUpdateParticipantTimeField.BYTE_LENGTH;
        if (!requestForOpenOrders.parse(data, cursor)) {
            return false;
        }
        cursor += RequestForOpenOrdersField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!normalMarketStatus.parse(data, cursor)) {
            return false;
        }
        cursor += NormalMarketStatusField.BYTE_LENGTH;
        if (!oddLotMarketStatus.parse(data, cursor)) {
            return false;
        }
        cursor += OddLotMarketStatusField.BYTE_LENGTH;
        if (!spotMarketStatus.parse(data, cursor)) {
            return false;
        }
        cursor += SpotMarketStatusField.BYTE_LENGTH;
        if (!auctionMarketStatus.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionMarketStatusField.BYTE_LENGTH;
        if (!callAuction1MarketStatus.parse(data, cursor)) {
            return false;
        }
        cursor += CallAuction1MarketStatusField.BYTE_LENGTH;
        return callAuction2MarketStatus.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = lastUpdateSecurityTime.encode(data, cursor);
        cursor = lastUpdateParticipantTime.encode(data, cursor);
        cursor = requestForOpenOrders.encode(data, cursor);
        if (buffer != null && buffer.length >= 10) {
            System.arraycopy(buffer, 9, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = normalMarketStatus.encode(data, cursor);
        cursor = oddLotMarketStatus.encode(data, cursor);
        cursor = spotMarketStatus.encode(data, cursor);
        cursor = auctionMarketStatus.encode(data, cursor);
        cursor = callAuction1MarketStatus.encode(data, cursor);
        cursor = callAuction2MarketStatus.encode(data, cursor);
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
            case "LastUpdateSecurityTime" -> Optional.of(lastUpdateSecurityTime);
            case "LastUpdateParticipantTime" -> Optional.of(lastUpdateParticipantTime);
            case "RequestForOpenOrders" -> Optional.of(requestForOpenOrders);
            case "NormalMarketStatus" -> Optional.of(normalMarketStatus);
            case "OddLotMarketStatus" -> Optional.of(oddLotMarketStatus);
            case "SpotMarketStatus" -> Optional.of(spotMarketStatus);
            case "AuctionMarketStatus" -> Optional.of(auctionMarketStatus);
            case "CallAuction1MarketStatus" -> Optional.of(callAuction1MarketStatus);
            case "CallAuction2MarketStatus" -> Optional.of(callAuction2MarketStatus);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof UpdateLocalDatabaseRequestMessage message)) {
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
        if (!(other instanceof UpdateLocalDatabaseRequestMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
