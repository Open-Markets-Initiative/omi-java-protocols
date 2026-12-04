package omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.ApplSeqNumField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.BidExecInstTypeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.BidTransTypeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.ChannelNoField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.HighLimitPriceField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.InvestorIdField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.InvestorNameField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.InvestorTypeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.LowLimitPriceField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.MdStreamIdField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.MemberIdField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.MemoField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.MinQtyField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.OrderQtyField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.PriceField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.SecondaryOrderIdField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.SecurityIdField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.SecurityIdSourceField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.SettlPeriodField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.SettlTypeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.SideField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.TradeDateField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.TraderCodeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.TransacTimeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Field;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Message;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.PrintOptions;

/**
 * Represents the OrderTickDataOfBidQuotationMessage message from the MulticastMarketData protocol.
 *
 * <p>Order tick carrying market data category 416, spot bond trading bidding deal, covering the bid order and bid reservation.</p>
 */
public final class OrderTickDataOfBidQuotationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 407;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Tick Data Of Bid Quotation Message";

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
     * Transaction member's ID
     */
    private final MemberIdField memberId = new MemberIdField();

    /**
     * Investor type
     */
    private final InvestorTypeField investorType = new InvestorTypeField();

    /**
     * Investor ID
     */
    private final InvestorIdField investorId = new InvestorIdField();

    /**
     * Investor name
     */
    private final InvestorNameField investorName = new InvestorNameField();

    /**
     * Trader code
     */
    private final TraderCodeField traderCode = new TraderCodeField();

    /**
     * Settlement period
     */
    private final SettlPeriodField settlPeriod = new SettlPeriodField();

    /**
     * Settlement type
     */
    private final SettlTypeField settlType = new SettlTypeField();

    /**
     * Memo
     */
    private final MemoField memo = new MemoField();

    /**
     * Bid session ID
     */
    private final SecondaryOrderIdField secondaryOrderId = new SecondaryOrderIdField();

    /**
     * Bid transaction type
     */
    private final BidTransTypeField bidTransType = new BidTransTypeField();

    /**
     * Bid transaction method
     */
    private final BidExecInstTypeField bidExecInstType = new BidExecInstTypeField();

    /**
     * Low limit price
     */
    private final LowLimitPriceField lowLimitPrice = new LowLimitPriceField();

    /**
     * High limit price, 0 means no high limit price
     */
    private final HighLimitPriceField highLimitPrice = new HighLimitPriceField();

    /**
     * Minimum number of transactions, applicable to Click Deal market data
     */
    private final MinQtyField minQty = new MinQtyField();

    /**
     * Trade date
     */
    private final TradeDateField tradeDate = new TradeDateField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(channelNo, applSeqNum, mdStreamId, securityId, securityIdSource, price, orderQty, side, transacTime, memberId, investorType, investorId, investorName, traderCode, settlPeriod, settlType, memo, secondaryOrderId, bidTransType, bidExecInstType, lowLimitPrice, highLimitPrice, minQty, tradeDate);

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
     * Transaction member's ID
     *
     * @return the MemberId field
     */
    public MemberIdField memberId() {
        return memberId;
    }

    /**
     * Investor type
     *
     * @return the InvestorType field
     */
    public InvestorTypeField investorType() {
        return investorType;
    }

    /**
     * Investor ID
     *
     * @return the InvestorId field
     */
    public InvestorIdField investorId() {
        return investorId;
    }

    /**
     * Investor name
     *
     * @return the InvestorName field
     */
    public InvestorNameField investorName() {
        return investorName;
    }

    /**
     * Trader code
     *
     * @return the TraderCode field
     */
    public TraderCodeField traderCode() {
        return traderCode;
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
     * Memo
     *
     * @return the Memo field
     */
    public MemoField memo() {
        return memo;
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
     * Bid transaction type
     *
     * @return the BidTransType field
     */
    public BidTransTypeField bidTransType() {
        return bidTransType;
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
     * Low limit price
     *
     * @return the LowLimitPrice field
     */
    public LowLimitPriceField lowLimitPrice() {
        return lowLimitPrice;
    }

    /**
     * High limit price, 0 means no high limit price
     *
     * @return the HighLimitPrice field
     */
    public HighLimitPriceField highLimitPrice() {
        return highLimitPrice;
    }

    /**
     * Minimum number of transactions, applicable to Click Deal market data
     *
     * @return the MinQty field
     */
    public MinQtyField minQty() {
        return minQty;
    }

    /**
     * Trade date
     *
     * @return the TradeDate field
     */
    public TradeDateField tradeDate() {
        return tradeDate;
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
        if (!memberId.parse(data, cursor)) {
            return false;
        }
        cursor += MemberIdField.BYTE_LENGTH;
        if (!investorType.parse(data, cursor)) {
            return false;
        }
        cursor += InvestorTypeField.BYTE_LENGTH;
        if (!investorId.parse(data, cursor)) {
            return false;
        }
        cursor += InvestorIdField.BYTE_LENGTH;
        if (!investorName.parse(data, cursor)) {
            return false;
        }
        cursor += InvestorNameField.BYTE_LENGTH;
        if (!traderCode.parse(data, cursor)) {
            return false;
        }
        cursor += TraderCodeField.BYTE_LENGTH;
        if (!settlPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += SettlPeriodField.BYTE_LENGTH;
        if (!settlType.parse(data, cursor)) {
            return false;
        }
        cursor += SettlTypeField.BYTE_LENGTH;
        if (!memo.parse(data, cursor)) {
            return false;
        }
        cursor += MemoField.BYTE_LENGTH;
        if (!secondaryOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += SecondaryOrderIdField.BYTE_LENGTH;
        if (!bidTransType.parse(data, cursor)) {
            return false;
        }
        cursor += BidTransTypeField.BYTE_LENGTH;
        if (!bidExecInstType.parse(data, cursor)) {
            return false;
        }
        cursor += BidExecInstTypeField.BYTE_LENGTH;
        if (!lowLimitPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LowLimitPriceField.BYTE_LENGTH;
        if (!highLimitPrice.parse(data, cursor)) {
            return false;
        }
        cursor += HighLimitPriceField.BYTE_LENGTH;
        if (!minQty.parse(data, cursor)) {
            return false;
        }
        cursor += MinQtyField.BYTE_LENGTH;
        return tradeDate.parse(data, cursor);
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
        cursor = memberId.encode(data, cursor);
        cursor = investorType.encode(data, cursor);
        cursor = investorId.encode(data, cursor);
        cursor = investorName.encode(data, cursor);
        cursor = traderCode.encode(data, cursor);
        cursor = settlPeriod.encode(data, cursor);
        cursor = settlType.encode(data, cursor);
        cursor = memo.encode(data, cursor);
        cursor = secondaryOrderId.encode(data, cursor);
        cursor = bidTransType.encode(data, cursor);
        cursor = bidExecInstType.encode(data, cursor);
        cursor = lowLimitPrice.encode(data, cursor);
        cursor = highLimitPrice.encode(data, cursor);
        cursor = minQty.encode(data, cursor);
        cursor = tradeDate.encode(data, cursor);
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
            case "MemberId" -> Optional.of(memberId);
            case "InvestorType" -> Optional.of(investorType);
            case "InvestorId" -> Optional.of(investorId);
            case "InvestorName" -> Optional.of(investorName);
            case "TraderCode" -> Optional.of(traderCode);
            case "SettlPeriod" -> Optional.of(settlPeriod);
            case "SettlType" -> Optional.of(settlType);
            case "Memo" -> Optional.of(memo);
            case "SecondaryOrderId" -> Optional.of(secondaryOrderId);
            case "BidTransType" -> Optional.of(bidTransType);
            case "BidExecInstType" -> Optional.of(bidExecInstType);
            case "LowLimitPrice" -> Optional.of(lowLimitPrice);
            case "HighLimitPrice" -> Optional.of(highLimitPrice);
            case "MinQty" -> Optional.of(minQty);
            case "TradeDate" -> Optional.of(tradeDate);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderTickDataOfBidQuotationMessage message)) {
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
        if (!(other instanceof OrderTickDataOfBidQuotationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
