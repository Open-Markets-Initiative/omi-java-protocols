package omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.ApplSeqNumField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.ChannelNoField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.ExpirationDaysField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.ExpirationTypeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.MdStreamIdField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.OrderQtyField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.PriceField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.SecurityIdField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.SecurityIdSourceField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.SideField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.TransacTimeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Field;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Message;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.PrintOptions;

/**
 * Represents the OrderTickDataOfSecurityLendingMessage message from the MulticastMarketData protocol.
 *
 * <p>Order tick carrying market data category 071, security lending.</p>
 */
public final class OrderTickDataOfSecurityLendingMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 53;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Tick Data Of Security Lending Message";

    /**
     * Channel code
     */
    private final ChannelNoField channelNo = new ChannelNoField();

    /**
     * Message sequence number, starting from 1
     */
    private final ApplSeqNumField applSeqNum = new ApplSeqNumField();

    /**
     * Category of market data
     */
    private final MdStreamIdField mdStreamId = new MdStreamIdField();

    /**
     * Security code
     */
    private final SecurityIdField securityId = new SecurityIdField();

    /**
     * Source of security code
     */
    private final SecurityIdSourceField securityIdSource = new SecurityIdSourceField();

    /**
     * Order price
     */
    private final PriceField price = new PriceField();

    /**
     * Quantity of orders
     */
    private final OrderQtyField orderQty = new OrderQtyField();

    /**
     * Side of buy or sell
     */
    private final SideField side = new SideField();

    /**
     * Time of order
     */
    private final TransacTimeField transacTime = new TransacTimeField();

    /**
     * Term, in days
     */
    private final ExpirationDaysField expirationDays = new ExpirationDaysField();

    /**
     * Type of term
     */
    private final ExpirationTypeField expirationType = new ExpirationTypeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(channelNo, applSeqNum, mdStreamId, securityId, securityIdSource, price, orderQty, side, transacTime, expirationDays, expirationType);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Channel code
     *
     * @return the ChannelNo field
     */
    public ChannelNoField channelNo() {
        return channelNo;
    }

    /**
     * Message sequence number, starting from 1
     *
     * @return the ApplSeqNum field
     */
    public ApplSeqNumField applSeqNum() {
        return applSeqNum;
    }

    /**
     * Category of market data
     *
     * @return the MdStreamId field
     */
    public MdStreamIdField mdStreamId() {
        return mdStreamId;
    }

    /**
     * Security code
     *
     * @return the SecurityId field
     */
    public SecurityIdField securityId() {
        return securityId;
    }

    /**
     * Source of security code
     *
     * @return the SecurityIdSource field
     */
    public SecurityIdSourceField securityIdSource() {
        return securityIdSource;
    }

    /**
     * Order price
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Quantity of orders
     *
     * @return the OrderQty field
     */
    public OrderQtyField orderQty() {
        return orderQty;
    }

    /**
     * Side of buy or sell
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Time of order
     *
     * @return the TransacTime field
     */
    public TransacTimeField transacTime() {
        return transacTime;
    }

    /**
     * Term, in days
     *
     * @return the ExpirationDays field
     */
    public ExpirationDaysField expirationDays() {
        return expirationDays;
    }

    /**
     * Type of term
     *
     * @return the ExpirationType field
     */
    public ExpirationTypeField expirationType() {
        return expirationType;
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
        if (!channelNo.parse(data, cursor)) {
            return false;
        }
        cursor += ChannelNoField.BYTE_LENGTH;
        if (!applSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += ApplSeqNumField.BYTE_LENGTH;
        if (!mdStreamId.parse(data, cursor)) {
            return false;
        }
        cursor += MdStreamIdField.BYTE_LENGTH;
        if (!securityId.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdField.BYTE_LENGTH;
        if (!securityIdSource.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdSourceField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!orderQty.parse(data, cursor)) {
            return false;
        }
        cursor += OrderQtyField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!transacTime.parse(data, cursor)) {
            return false;
        }
        cursor += TransacTimeField.BYTE_LENGTH;
        if (!expirationDays.parse(data, cursor)) {
            return false;
        }
        cursor += ExpirationDaysField.BYTE_LENGTH;
        return expirationType.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = channelNo.encode(data, cursor);
        cursor = applSeqNum.encode(data, cursor);
        cursor = mdStreamId.encode(data, cursor);
        cursor = securityId.encode(data, cursor);
        cursor = securityIdSource.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = orderQty.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = transacTime.encode(data, cursor);
        cursor = expirationDays.encode(data, cursor);
        cursor = expirationType.encode(data, cursor);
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
            case "ChannelNo" -> Optional.of(channelNo);
            case "ApplSeqNum" -> Optional.of(applSeqNum);
            case "MdStreamId" -> Optional.of(mdStreamId);
            case "SecurityId" -> Optional.of(securityId);
            case "SecurityIdSource" -> Optional.of(securityIdSource);
            case "Price" -> Optional.of(price);
            case "OrderQty" -> Optional.of(orderQty);
            case "Side" -> Optional.of(side);
            case "TransacTime" -> Optional.of(transacTime);
            case "ExpirationDays" -> Optional.of(expirationDays);
            case "ExpirationType" -> Optional.of(expirationType);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderTickDataOfSecurityLendingMessage message)) {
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
        if (!(other instanceof OrderTickDataOfSecurityLendingMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
