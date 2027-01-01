package omi.sse.ssesecurities.mdgw.is120.v0_63.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.sse.ssesecurities.mdgw.is120.v0_63.branches.TickbytickMarketDataMessageExtendfields;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.ApplseqnumField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.ExectypeField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.MdstreamidField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.OrderqtyField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.PriceField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.SecurityidField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.TickbytickMarketDataMessageChannelnoField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.TickbytickMarketDataMessageSecuritytypeField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.TransacttimeField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.Field;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.Message;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.PrintOptions;

/**
 * Represents the TickbytickMarketDataMessage message from the Mdgw protocol.
 *
 * <p>Tick-by-tick market data includes tick-by-tick orders and tick-by-tick trades, sent in one data stream in the order they occur. Tick-by-tick order and tick-by-tick trade messages in the same channel share one continuous numbering of the message record number (ApplSeqNum). The client must use the continuity of the tick-by-tick sequence numbers to detect packet loss, and request retransmission over the TCP connection.</p>
 */
public final class TickbytickMarketDataMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 98;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Tick-by-Tick Market Data Message";

    /**
     * Security type
     */
    private final TickbytickMarketDataMessageSecuritytypeField tickbytickMarketDataMessageSecuritytype = new TickbytickMarketDataMessageSecuritytypeField();

    /**
     * Channel number
     */
    private final TickbytickMarketDataMessageChannelnoField tickbytickMarketDataMessageChannelno = new TickbytickMarketDataMessageChannelnoField();

    /**
     * Message record number, counted from 1
     */
    private final ApplseqnumField applseqnum = new ApplseqnumField();

    /**
     * Market data category
     */
    private final MdstreamidField mdstreamid = new MdstreamidField();

    /**
     * Product code
     */
    private final SecurityidField securityid = new SecurityidField();

    /**
     * Time the order or trade market data was generated: HHMMSSsss
     */
    private final TransacttimeField transacttime = new TransacttimeField();

    /**
     * Type
     */
    private final ExectypeField exectype = new ExectypeField();

    /**
     * For a tick-by-tick order, the order price; it is 0 when an intention declaration does not fill in a price or when an order is deleted. For a tick-by-tick trade, the trade price.
     */
    private final PriceField price = new PriceField();

    /**
     * For a tick-by-tick order, the order quantity; it is 0 when an intention declaration does not fill in a quantity or when an order is deleted. For a tick-by-tick trade, the trade quantity.
     */
    private final OrderqtyField orderqty = new OrderqtyField();

    /**
     * Branch
     */
    private final TickbytickMarketDataMessageExtendfields tickbytickMarketDataMessageExtendfields = new TickbytickMarketDataMessageExtendfields();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(tickbytickMarketDataMessageSecuritytype, tickbytickMarketDataMessageChannelno, applseqnum, mdstreamid, securityid, transacttime, exectype, price, orderqty);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Security type
     *
     * @return the TickbytickMarketDataMessageSecuritytype field
     */
    public TickbytickMarketDataMessageSecuritytypeField tickbytickMarketDataMessageSecuritytype() {
        return tickbytickMarketDataMessageSecuritytype;
    }

    /**
     * Channel number
     *
     * @return the TickbytickMarketDataMessageChannelno field
     */
    public TickbytickMarketDataMessageChannelnoField tickbytickMarketDataMessageChannelno() {
        return tickbytickMarketDataMessageChannelno;
    }

    /**
     * Message record number, counted from 1
     *
     * @return the Applseqnum field
     */
    public ApplseqnumField applseqnum() {
        return applseqnum;
    }

    /**
     * Market data category
     *
     * @return the Mdstreamid field
     */
    public MdstreamidField mdstreamid() {
        return mdstreamid;
    }

    /**
     * Product code
     *
     * @return the Securityid field
     */
    public SecurityidField securityid() {
        return securityid;
    }

    /**
     * Time the order or trade market data was generated: HHMMSSsss
     *
     * @return the Transacttime field
     */
    public TransacttimeField transacttime() {
        return transacttime;
    }

    /**
     * Type
     *
     * @return the Exectype field
     */
    public ExectypeField exectype() {
        return exectype;
    }

    /**
     * For a tick-by-tick order, the order price; it is 0 when an intention declaration does not fill in a price or when an order is deleted. For a tick-by-tick trade, the trade price.
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * For a tick-by-tick order, the order quantity; it is 0 when an intention declaration does not fill in a quantity or when an order is deleted. For a tick-by-tick trade, the trade quantity.
     *
     * @return the Orderqty field
     */
    public OrderqtyField orderqty() {
        return orderqty;
    }

    /**
     * Branch
     *
     * @return the TickbytickMarketDataMessageExtendfields record
     */
    public TickbytickMarketDataMessageExtendfields tickbytickMarketDataMessageExtendfields() {
        return tickbytickMarketDataMessageExtendfields;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + tickbytickMarketDataMessageExtendfields.byteLength() - TickbytickMarketDataMessageExtendfields.MINIMUM_BYTE_LENGTH;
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
        if (!tickbytickMarketDataMessageSecuritytype.parse(data, cursor)) {
            return false;
        }
        cursor += TickbytickMarketDataMessageSecuritytypeField.BYTE_LENGTH;
        if (!tickbytickMarketDataMessageChannelno.parse(data, cursor)) {
            return false;
        }
        cursor += TickbytickMarketDataMessageChannelnoField.BYTE_LENGTH;
        if (!applseqnum.parse(data, cursor)) {
            return false;
        }
        cursor += ApplseqnumField.BYTE_LENGTH;
        if (!mdstreamid.parse(data, cursor)) {
            return false;
        }
        cursor += MdstreamidField.BYTE_LENGTH;
        if (!securityid.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityidField.BYTE_LENGTH;
        if (!transacttime.parse(data, cursor)) {
            return false;
        }
        cursor += TransacttimeField.BYTE_LENGTH;
        if (!exectype.parse(data, cursor)) {
            return false;
        }
        cursor += ExectypeField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!orderqty.parse(data, cursor)) {
            return false;
        }
        cursor += OrderqtyField.BYTE_LENGTH;
        if (!tickbytickMarketDataMessageExtendfields.parseFrom(mdstreamid, data, cursor, end)) {
            return false;
        }
        cursor += tickbytickMarketDataMessageExtendfields.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        tickbytickMarketDataMessageExtendfields.writeKey(mdstreamid);
        int cursor = offset;
        cursor = tickbytickMarketDataMessageSecuritytype.encode(data, cursor);
        cursor = tickbytickMarketDataMessageChannelno.encode(data, cursor);
        cursor = applseqnum.encode(data, cursor);
        cursor = mdstreamid.encode(data, cursor);
        cursor = securityid.encode(data, cursor);
        cursor = transacttime.encode(data, cursor);
        cursor = exectype.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = orderqty.encode(data, cursor);
        cursor = tickbytickMarketDataMessageExtendfields.encode(data, cursor);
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
        tickbytickMarketDataMessageExtendfields.clear();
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
            if (field != mdstreamid && !field.isRecognized()) {
                return false;
            }
        }
        return tickbytickMarketDataMessageExtendfields.isRecognized();
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (field != mdstreamid && !field.isValid()) {
                return false;
            }
        }
        if (!tickbytickMarketDataMessageExtendfields.isValid()) {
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
            case "TickbytickMarketDataMessageSecuritytype" -> Optional.of(tickbytickMarketDataMessageSecuritytype);
            case "TickbytickMarketDataMessageChannelno" -> Optional.of(tickbytickMarketDataMessageChannelno);
            case "Applseqnum" -> Optional.of(applseqnum);
            case "Mdstreamid" -> Optional.of(mdstreamid);
            case "Securityid" -> Optional.of(securityid);
            case "Transacttime" -> Optional.of(transacttime);
            case "Exectype" -> Optional.of(exectype);
            case "Price" -> Optional.of(price);
            case "Orderqty" -> Optional.of(orderqty);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TickbytickMarketDataMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(tickbytickMarketDataMessageExtendfields.diffFields(message.tickbytickMarketDataMessageExtendfields));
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
            builder.append(", ");
            tickbytickMarketDataMessageExtendfields.toFormattedString(builder, options);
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
        tickbytickMarketDataMessageExtendfields.toFormattedString(builder, nested);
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
        if (!(other instanceof TickbytickMarketDataMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && tickbytickMarketDataMessageExtendfields.equals(message.tickbytickMarketDataMessageExtendfields);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, tickbytickMarketDataMessageExtendfields);
    }
}
