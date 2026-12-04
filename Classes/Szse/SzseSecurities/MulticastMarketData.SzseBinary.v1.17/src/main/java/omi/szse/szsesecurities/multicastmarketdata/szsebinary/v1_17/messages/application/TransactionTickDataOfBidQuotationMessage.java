package omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.ApplSeqNumField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.BidApplSeqNumField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.BidExecInstTypeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.ChannelNoField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.ExecTypeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.LastPxField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.LastQtyField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.MarginPriceField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.MdStreamIdField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.OfferApplSeqNumField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.SecondaryOrderIdField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.SecurityIdField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.SecurityIdSourceField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.SettlPeriodField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.SettlTypeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.TransacTimeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Field;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Message;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.PrintOptions;

/**
 * Represents the TransactionTickDataOfBidQuotationMessage message from the MulticastMarketData protocol.
 *
 * <p>Transaction tick carrying market data category 416, spot bond trading bidding deal.</p>
 */
public final class TransactionTickDataOfBidQuotationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 95;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Transaction Tick Data Of Bid Quotation Message";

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
     * Index of buy order, starting from 1, 0 stands for no related orders
     */
    private final BidApplSeqNumField bidApplSeqNum = new BidApplSeqNumField();

    /**
     * Index of sell order, starting from 1, 0 stands for no related orders
     */
    private final OfferApplSeqNumField offerApplSeqNum = new OfferApplSeqNumField();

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
    private final LastPxField lastPx = new LastPxField();

    /**
     * Order volume
     */
    private final LastQtyField lastQty = new LastQtyField();

    /**
     * Type of Execution
     */
    private final ExecTypeField execType = new ExecTypeField();

    /**
     * Time of order
     */
    private final TransacTimeField transacTime = new TransacTimeField();

    /**
     * Settlement period
     */
    private final SettlPeriodField settlPeriod = new SettlPeriodField();

    /**
     * Settlement type
     */
    private final SettlTypeField settlType = new SettlTypeField();

    /**
     * Bid session ID
     */
    private final SecondaryOrderIdField secondaryOrderId = new SecondaryOrderIdField();

    /**
     * Bid transaction method
     */
    private final BidExecInstTypeField bidExecInstType = new BidExecInstTypeField();

    /**
     * Marginal price. Reveals the marginal price of a bidding transaction won by multiple entities at a single price or at multiple prices; meaningless for other bidding transaction methods, fixed fill -999999999.9999
     */
    private final MarginPriceField marginPrice = new MarginPriceField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(channelNo, applSeqNum, mdStreamId, bidApplSeqNum, offerApplSeqNum, securityId, securityIdSource, lastPx, lastQty, execType, transacTime, settlPeriod, settlType, secondaryOrderId, bidExecInstType, marginPrice);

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
     * Index of buy order, starting from 1, 0 stands for no related orders
     *
     * @return the BidApplSeqNum field
     */
    public BidApplSeqNumField bidApplSeqNum() {
        return bidApplSeqNum;
    }

    /**
     * Index of sell order, starting from 1, 0 stands for no related orders
     *
     * @return the OfferApplSeqNum field
     */
    public OfferApplSeqNumField offerApplSeqNum() {
        return offerApplSeqNum;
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
     * @return the LastPx field
     */
    public LastPxField lastPx() {
        return lastPx;
    }

    /**
     * Order volume
     *
     * @return the LastQty field
     */
    public LastQtyField lastQty() {
        return lastQty;
    }

    /**
     * Type of Execution
     *
     * @return the ExecType field
     */
    public ExecTypeField execType() {
        return execType;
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
     * Settlement period
     *
     * @return the SettlPeriod field
     */
    public SettlPeriodField settlPeriod() {
        return settlPeriod;
    }

    /**
     * Settlement type
     *
     * @return the SettlType field
     */
    public SettlTypeField settlType() {
        return settlType;
    }

    /**
     * Bid session ID
     *
     * @return the SecondaryOrderId field
     */
    public SecondaryOrderIdField secondaryOrderId() {
        return secondaryOrderId;
    }

    /**
     * Bid transaction method
     *
     * @return the BidExecInstType field
     */
    public BidExecInstTypeField bidExecInstType() {
        return bidExecInstType;
    }

    /**
     * Marginal price. Reveals the marginal price of a bidding transaction won by multiple entities at a single price or at multiple prices; meaningless for other bidding transaction methods, fixed fill -999999999.9999
     *
     * @return the MarginPrice field
     */
    public MarginPriceField marginPrice() {
        return marginPrice;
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
        if (!bidApplSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += BidApplSeqNumField.BYTE_LENGTH;
        if (!offerApplSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += OfferApplSeqNumField.BYTE_LENGTH;
        if (!securityId.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdField.BYTE_LENGTH;
        if (!securityIdSource.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdSourceField.BYTE_LENGTH;
        if (!lastPx.parse(data, cursor)) {
            return false;
        }
        cursor += LastPxField.BYTE_LENGTH;
        if (!lastQty.parse(data, cursor)) {
            return false;
        }
        cursor += LastQtyField.BYTE_LENGTH;
        if (!execType.parse(data, cursor)) {
            return false;
        }
        cursor += ExecTypeField.BYTE_LENGTH;
        if (!transacTime.parse(data, cursor)) {
            return false;
        }
        cursor += TransacTimeField.BYTE_LENGTH;
        if (!settlPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += SettlPeriodField.BYTE_LENGTH;
        if (!settlType.parse(data, cursor)) {
            return false;
        }
        cursor += SettlTypeField.BYTE_LENGTH;
        if (!secondaryOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += SecondaryOrderIdField.BYTE_LENGTH;
        if (!bidExecInstType.parse(data, cursor)) {
            return false;
        }
        cursor += BidExecInstTypeField.BYTE_LENGTH;
        return marginPrice.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = channelNo.encode(data, cursor);
        cursor = applSeqNum.encode(data, cursor);
        cursor = mdStreamId.encode(data, cursor);
        cursor = bidApplSeqNum.encode(data, cursor);
        cursor = offerApplSeqNum.encode(data, cursor);
        cursor = securityId.encode(data, cursor);
        cursor = securityIdSource.encode(data, cursor);
        cursor = lastPx.encode(data, cursor);
        cursor = lastQty.encode(data, cursor);
        cursor = execType.encode(data, cursor);
        cursor = transacTime.encode(data, cursor);
        cursor = settlPeriod.encode(data, cursor);
        cursor = settlType.encode(data, cursor);
        cursor = secondaryOrderId.encode(data, cursor);
        cursor = bidExecInstType.encode(data, cursor);
        cursor = marginPrice.encode(data, cursor);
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
            case "BidApplSeqNum" -> Optional.of(bidApplSeqNum);
            case "OfferApplSeqNum" -> Optional.of(offerApplSeqNum);
            case "SecurityId" -> Optional.of(securityId);
            case "SecurityIdSource" -> Optional.of(securityIdSource);
            case "LastPx" -> Optional.of(lastPx);
            case "LastQty" -> Optional.of(lastQty);
            case "ExecType" -> Optional.of(execType);
            case "TransacTime" -> Optional.of(transacTime);
            case "SettlPeriod" -> Optional.of(settlPeriod);
            case "SettlType" -> Optional.of(settlType);
            case "SecondaryOrderId" -> Optional.of(secondaryOrderId);
            case "BidExecInstType" -> Optional.of(bidExecInstType);
            case "MarginPrice" -> Optional.of(marginPrice);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TransactionTickDataOfBidQuotationMessage message)) {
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
        if (!(other instanceof TransactionTickDataOfBidQuotationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
