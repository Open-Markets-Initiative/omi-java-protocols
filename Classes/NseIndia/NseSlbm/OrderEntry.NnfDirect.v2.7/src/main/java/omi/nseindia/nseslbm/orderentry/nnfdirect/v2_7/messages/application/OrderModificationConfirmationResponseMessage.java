package omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.AccountNumberField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.AuctionNumberField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.BookTypeField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.BranchIdField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.BrokerIdField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.BuySellField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.CompetitorPeriodField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.DisclosedVolField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.DisclosedVolRemainingField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.EntryDateTimeField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.ExecTimeStampField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.LastModifiedField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.MinFillAonField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.ModCxlByField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.NnfFieldField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.OeRemarksField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.OpBrokerIdField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.OrderNumberField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.OrderTypeField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.ParticipantTypeField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.PriceField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.ProClientField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.ReasonCodeField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.ReverseLegSettlDateField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.SettlementPeriodField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.SettlorField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.SolicitorPeriodField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.StOrderFlagsField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.SuspendedField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.TotalVolRemainingField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.TraderIdField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.TransactionIdField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.TriggerPriceField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.VolumeField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.fields.VolumeFilledTodayField;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.structs.SecInfo;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Field;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Message;
import omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.PrintOptions;

/**
 * Represents the OrderModificationConfirmationResponseMessage message from the OrderEntry protocol.
 *
 * <p>Sent as ORDER_MOD_CONFIRMATION when a modification is confirmed, or its freeze is approved</p>
 */
public final class OrderModificationConfirmationResponseMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 174;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Modification Confirmation Response Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 1, 1, 7, 1, 10, 4, 170, 2 };

    /**
     * C for a competitor order and S for a solicitor order
     */
    private final ParticipantTypeField participantType = new ParticipantTypeField();

    /**
     * Default competitor period for auction
     */
    private final CompetitorPeriodField competitorPeriod = new CompetitorPeriodField();

    /**
     * Default solicitor period for auction
     */
    private final SolicitorPeriodField solicitorPeriod = new SolicitorPeriodField();

    /**
     * Which person modified or cancelled the order
     */
    private final ModCxlByField modCxlBy = new ModCxlByField();

    /**
     * Reason code for an order request rejection or an order being frozen
     */
    private final ReasonCodeField reasonCode = new ReasonCodeField();

    /**
     * Auction number for an auction order, else zero
     */
    private final AuctionNumberField auctionNumber = new AuctionNumberField();

    /**
     * Counter party broker code of a negotiated trade order
     */
    private final OpBrokerIdField opBrokerId = new OpBrokerIdField();

    /**
     * Whether the security is suspended; C if the broker is in closeout
     */
    private final SuspendedField suspended = new SuspendedField();

    /**
     * Order number: a two digit stream number followed by a fourteen digit sequence number
     */
    private final OrderNumberField orderNumber = new OrderNumberField();

    /**
     * Trader account number, or the broker code for the broker's own order
     */
    private final AccountNumberField accountNumber = new AccountNumberField();

    /**
     * Type of order
     */
    private final BookTypeField bookType = new BookTypeField();

    /**
     * Whether the order is a buy or a sell; for SLBM buy is borrow and sell is lend
     */
    private final BuySellField buySell = new BuySellField();

    /**
     * Quantity to be disclosed to the market
     */
    private final DisclosedVolField disclosedVol = new DisclosedVolField();

    /**
     * Disclosed volume remaining after trades
     */
    private final DisclosedVolRemainingField disclosedVolRemaining = new DisclosedVolRemainingField();

    /**
     * Total quantity remaining after trades
     */
    private final TotalVolRemainingField totalVolRemaining = new TotalVolRemainingField();

    /**
     * Quantity of the order
     */
    private final VolumeField volume = new VolumeField();

    /**
     * Total quantity traded in the day
     */
    private final VolumeFilledTodayField volumeFilledToday = new VolumeFilledTodayField();

    /**
     * Price of the order, multiplied by 100; zero for a market order
     */
    private final PriceField price = new PriceField();

    /**
     * Trigger price of a stop loss order, multiplied by 100
     */
    private final TriggerPriceField triggerPrice = new TriggerPriceField();

    /**
     * Reverse leg settlement date of the contract
     */
    private final ReverseLegSettlDateField reverseLegSettlDate = new ReverseLegSettlDateField();

    /**
     * Time the order was confirmed; zero on entry
     */
    private final EntryDateTimeField entryDateTime = new EntryDateTimeField();

    /**
     * Minimum fill quantity when the minimum fill attribute is set
     */
    private final MinFillAonField minFillAon = new MinFillAonField();

    /**
     * Time the order was last modified, in seconds from midnight of January 1 1980
     */
    private final LastModifiedField lastModified = new LastModifiedField();

    /**
     * Attributes of an order, packed into 2 bytes
     */
    private final StOrderFlagsField stOrderFlags = new StOrderFlagsField();

    /**
     * Branch the broker belongs to
     */
    private final BranchIdField branchId = new BranchIdField();

    /**
     * User ID
     */
    private final TraderIdField traderId = new TraderIdField();

    /**
     * Trading member ID
     */
    private final BrokerIdField brokerId = new BrokerIdField();

    /**
     * Remarks the dealer enters about the order
     */
    private final OeRemarksField oeRemarks = new OeRemarksField();

    /**
     * Echo back field, returned as sent with no validation
     */
    private final TransactionIdField transactionId = new TransactionIdField();

    /**
     * Participant responsible for settling the trades through the custodians
     */
    private final SettlorField settlor = new SettlorField();

    /**
     * Whether the order is a client's, a broker's or a warehousing order
     */
    private final ProClientField proClient = new ProClientField();

    /**
     * Number of days in a settlement cycle
     */
    private final SettlementPeriodField settlementPeriod = new SettlementPeriodField();

    /**
     * Pin code, branch and terminal of the dealer, followed by the algo, vendor and exchange digits
     */
    private final NnfFieldField nnfField = new NnfFieldField();

    /**
     * Time the order was written to the order book; zero on sending
     */
    private final ExecTimeStampField execTimeStamp = new ExecTimeStampField();

    /**
     * Blank for a normal order, RC for a recall order and RP for a repay order
     */
    private final OrderTypeField orderType = new OrderTypeField();

    /**
     * SEC_INFO
     */
    private final SecInfo secInfo = new SecInfo();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(participantType), List.<Field>of(competitorPeriod), List.<Field>of(solicitorPeriod), List.<Field>of(modCxlBy), List.<Field>of(reasonCode), secInfo.fields(), List.<Field>of(auctionNumber), List.<Field>of(opBrokerId), List.<Field>of(suspended), List.<Field>of(orderNumber), List.<Field>of(accountNumber), List.<Field>of(bookType), List.<Field>of(buySell), List.<Field>of(disclosedVol), List.<Field>of(disclosedVolRemaining), List.<Field>of(totalVolRemaining), List.<Field>of(volume), List.<Field>of(volumeFilledToday), List.<Field>of(price), List.<Field>of(triggerPrice), List.<Field>of(reverseLegSettlDate), List.<Field>of(entryDateTime), List.<Field>of(minFillAon), List.<Field>of(lastModified), List.<Field>of(stOrderFlags), List.<Field>of(branchId), List.<Field>of(traderId), List.<Field>of(brokerId), List.<Field>of(oeRemarks), List.<Field>of(transactionId), List.<Field>of(settlor), List.<Field>of(proClient), List.<Field>of(settlementPeriod), List.<Field>of(nnfField), List.<Field>of(execTimeStamp), List.<Field>of(orderType)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * C for a competitor order and S for a solicitor order
     *
     * @return the ParticipantType field
     */
    public ParticipantTypeField participantType() {
        return participantType;
    }

    /**
     * Default competitor period for auction
     *
     * @return the CompetitorPeriod field
     */
    public CompetitorPeriodField competitorPeriod() {
        return competitorPeriod;
    }

    /**
     * Default solicitor period for auction
     *
     * @return the SolicitorPeriod field
     */
    public SolicitorPeriodField solicitorPeriod() {
        return solicitorPeriod;
    }

    /**
     * Which person modified or cancelled the order
     *
     * @return the ModCxlBy field
     */
    public ModCxlByField modCxlBy() {
        return modCxlBy;
    }

    /**
     * Reason code for an order request rejection or an order being frozen
     *
     * @return the ReasonCode field
     */
    public ReasonCodeField reasonCode() {
        return reasonCode;
    }

    /**
     * Auction number for an auction order, else zero
     *
     * @return the AuctionNumber field
     */
    public AuctionNumberField auctionNumber() {
        return auctionNumber;
    }

    /**
     * Counter party broker code of a negotiated trade order
     *
     * @return the OpBrokerId field
     */
    public OpBrokerIdField opBrokerId() {
        return opBrokerId;
    }

    /**
     * Whether the security is suspended; C if the broker is in closeout
     *
     * @return the Suspended field
     */
    public SuspendedField suspended() {
        return suspended;
    }

    /**
     * Order number: a two digit stream number followed by a fourteen digit sequence number
     *
     * @return the OrderNumber field
     */
    public OrderNumberField orderNumber() {
        return orderNumber;
    }

    /**
     * Trader account number, or the broker code for the broker's own order
     *
     * @return the AccountNumber field
     */
    public AccountNumberField accountNumber() {
        return accountNumber;
    }

    /**
     * Type of order
     *
     * @return the BookType field
     */
    public BookTypeField bookType() {
        return bookType;
    }

    /**
     * Whether the order is a buy or a sell; for SLBM buy is borrow and sell is lend
     *
     * @return the BuySell field
     */
    public BuySellField buySell() {
        return buySell;
    }

    /**
     * Quantity to be disclosed to the market
     *
     * @return the DisclosedVol field
     */
    public DisclosedVolField disclosedVol() {
        return disclosedVol;
    }

    /**
     * Disclosed volume remaining after trades
     *
     * @return the DisclosedVolRemaining field
     */
    public DisclosedVolRemainingField disclosedVolRemaining() {
        return disclosedVolRemaining;
    }

    /**
     * Total quantity remaining after trades
     *
     * @return the TotalVolRemaining field
     */
    public TotalVolRemainingField totalVolRemaining() {
        return totalVolRemaining;
    }

    /**
     * Quantity of the order
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * Total quantity traded in the day
     *
     * @return the VolumeFilledToday field
     */
    public VolumeFilledTodayField volumeFilledToday() {
        return volumeFilledToday;
    }

    /**
     * Price of the order, multiplied by 100; zero for a market order
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Trigger price of a stop loss order, multiplied by 100
     *
     * @return the TriggerPrice field
     */
    public TriggerPriceField triggerPrice() {
        return triggerPrice;
    }

    /**
     * Reverse leg settlement date of the contract
     *
     * @return the ReverseLegSettlDate field
     */
    public ReverseLegSettlDateField reverseLegSettlDate() {
        return reverseLegSettlDate;
    }

    /**
     * Time the order was confirmed; zero on entry
     *
     * @return the EntryDateTime field
     */
    public EntryDateTimeField entryDateTime() {
        return entryDateTime;
    }

    /**
     * Minimum fill quantity when the minimum fill attribute is set
     *
     * @return the MinFillAon field
     */
    public MinFillAonField minFillAon() {
        return minFillAon;
    }

    /**
     * Time the order was last modified, in seconds from midnight of January 1 1980
     *
     * @return the LastModified field
     */
    public LastModifiedField lastModified() {
        return lastModified;
    }

    /**
     * Attributes of an order, packed into 2 bytes
     *
     * @return the StOrderFlags field
     */
    public StOrderFlagsField stOrderFlags() {
        return stOrderFlags;
    }

    /**
     * Branch the broker belongs to
     *
     * @return the BranchId field
     */
    public BranchIdField branchId() {
        return branchId;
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
     * Trading member ID
     *
     * @return the BrokerId field
     */
    public BrokerIdField brokerId() {
        return brokerId;
    }

    /**
     * Remarks the dealer enters about the order
     *
     * @return the OeRemarks field
     */
    public OeRemarksField oeRemarks() {
        return oeRemarks;
    }

    /**
     * Echo back field, returned as sent with no validation
     *
     * @return the TransactionId field
     */
    public TransactionIdField transactionId() {
        return transactionId;
    }

    /**
     * Participant responsible for settling the trades through the custodians
     *
     * @return the Settlor field
     */
    public SettlorField settlor() {
        return settlor;
    }

    /**
     * Whether the order is a client's, a broker's or a warehousing order
     *
     * @return the ProClient field
     */
    public ProClientField proClient() {
        return proClient;
    }

    /**
     * Number of days in a settlement cycle
     *
     * @return the SettlementPeriod field
     */
    public SettlementPeriodField settlementPeriod() {
        return settlementPeriod;
    }

    /**
     * Pin code, branch and terminal of the dealer, followed by the algo, vendor and exchange digits
     *
     * @return the NnfField field
     */
    public NnfFieldField nnfField() {
        return nnfField;
    }

    /**
     * Time the order was written to the order book; zero on sending
     *
     * @return the ExecTimeStamp field
     */
    public ExecTimeStampField execTimeStamp() {
        return execTimeStamp;
    }

    /**
     * Blank for a normal order, RC for a recall order and RP for a repay order
     *
     * @return the OrderType field
     */
    public OrderTypeField orderType() {
        return orderType;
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
        if (!participantType.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantTypeField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!competitorPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += CompetitorPeriodField.BYTE_LENGTH;
        if (!solicitorPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += SolicitorPeriodField.BYTE_LENGTH;
        if (!modCxlBy.parse(data, cursor)) {
            return false;
        }
        cursor += ModCxlByField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!reasonCode.parse(data, cursor)) {
            return false;
        }
        cursor += ReasonCodeField.BYTE_LENGTH;
        cursor += 4; // padding
        if (!secInfo.parseFrom(data, cursor, end - 148)) {
            return false;
        }
        cursor += secInfo.byteLength();
        if (!auctionNumber.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionNumberField.BYTE_LENGTH;
        if (!opBrokerId.parse(data, cursor)) {
            return false;
        }
        cursor += OpBrokerIdField.BYTE_LENGTH;
        if (!suspended.parse(data, cursor)) {
            return false;
        }
        cursor += SuspendedField.BYTE_LENGTH;
        if (!orderNumber.parse(data, cursor)) {
            return false;
        }
        cursor += OrderNumberField.BYTE_LENGTH;
        if (!accountNumber.parse(data, cursor)) {
            return false;
        }
        cursor += AccountNumberField.BYTE_LENGTH;
        if (!bookType.parse(data, cursor)) {
            return false;
        }
        cursor += BookTypeField.BYTE_LENGTH;
        if (!buySell.parse(data, cursor)) {
            return false;
        }
        cursor += BuySellField.BYTE_LENGTH;
        if (!disclosedVol.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedVolField.BYTE_LENGTH;
        if (!disclosedVolRemaining.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedVolRemainingField.BYTE_LENGTH;
        if (!totalVolRemaining.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolRemainingField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!volumeFilledToday.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeFilledTodayField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!triggerPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TriggerPriceField.BYTE_LENGTH;
        if (!reverseLegSettlDate.parse(data, cursor)) {
            return false;
        }
        cursor += ReverseLegSettlDateField.BYTE_LENGTH;
        if (!entryDateTime.parse(data, cursor)) {
            return false;
        }
        cursor += EntryDateTimeField.BYTE_LENGTH;
        if (!minFillAon.parse(data, cursor)) {
            return false;
        }
        cursor += MinFillAonField.BYTE_LENGTH;
        if (!lastModified.parse(data, cursor)) {
            return false;
        }
        cursor += LastModifiedField.BYTE_LENGTH;
        if (!stOrderFlags.parse(data, cursor)) {
            return false;
        }
        cursor += StOrderFlagsField.BYTE_LENGTH;
        if (!branchId.parse(data, cursor)) {
            return false;
        }
        cursor += BranchIdField.BYTE_LENGTH;
        if (!traderId.parse(data, cursor)) {
            return false;
        }
        cursor += TraderIdField.BYTE_LENGTH;
        if (!brokerId.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerIdField.BYTE_LENGTH;
        if (!oeRemarks.parse(data, cursor)) {
            return false;
        }
        cursor += OeRemarksField.BYTE_LENGTH;
        if (!transactionId.parse(data, cursor)) {
            return false;
        }
        cursor += TransactionIdField.BYTE_LENGTH;
        if (!settlor.parse(data, cursor)) {
            return false;
        }
        cursor += SettlorField.BYTE_LENGTH;
        if (!proClient.parse(data, cursor)) {
            return false;
        }
        cursor += ProClientField.BYTE_LENGTH;
        if (!settlementPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementPeriodField.BYTE_LENGTH;
        if (!nnfField.parse(data, cursor)) {
            return false;
        }
        cursor += NnfFieldField.BYTE_LENGTH;
        if (!execTimeStamp.parse(data, cursor)) {
            return false;
        }
        cursor += ExecTimeStampField.BYTE_LENGTH;
        cursor += 2; // padding
        return orderType.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = participantType.encode(data, cursor);
        if (buffer != null && buffer.length >= 2) {
            System.arraycopy(buffer, 1, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = competitorPeriod.encode(data, cursor);
        cursor = solicitorPeriod.encode(data, cursor);
        cursor = modCxlBy.encode(data, cursor);
        if (buffer != null && buffer.length >= 8) {
            System.arraycopy(buffer, 7, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = reasonCode.encode(data, cursor);
        if (buffer != null && buffer.length >= 14) {
            System.arraycopy(buffer, 10, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = secInfo.encode(data, cursor);
        cursor = auctionNumber.encode(data, cursor);
        cursor = opBrokerId.encode(data, cursor);
        cursor = suspended.encode(data, cursor);
        cursor = orderNumber.encode(data, cursor);
        cursor = accountNumber.encode(data, cursor);
        cursor = bookType.encode(data, cursor);
        cursor = buySell.encode(data, cursor);
        cursor = disclosedVol.encode(data, cursor);
        cursor = disclosedVolRemaining.encode(data, cursor);
        cursor = totalVolRemaining.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = volumeFilledToday.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = triggerPrice.encode(data, cursor);
        cursor = reverseLegSettlDate.encode(data, cursor);
        cursor = entryDateTime.encode(data, cursor);
        cursor = minFillAon.encode(data, cursor);
        cursor = lastModified.encode(data, cursor);
        cursor = stOrderFlags.encode(data, cursor);
        cursor = branchId.encode(data, cursor);
        cursor = traderId.encode(data, cursor);
        cursor = brokerId.encode(data, cursor);
        cursor = oeRemarks.encode(data, cursor);
        cursor = transactionId.encode(data, cursor);
        cursor = settlor.encode(data, cursor);
        cursor = proClient.encode(data, cursor);
        cursor = settlementPeriod.encode(data, cursor);
        cursor = nnfField.encode(data, cursor);
        cursor = execTimeStamp.encode(data, cursor);
        if (buffer != null && buffer.length >= 172) {
            System.arraycopy(buffer, 170, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = orderType.encode(data, cursor);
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
            case "ParticipantType" -> Optional.of(participantType);
            case "CompetitorPeriod" -> Optional.of(competitorPeriod);
            case "SolicitorPeriod" -> Optional.of(solicitorPeriod);
            case "ModCxlBy" -> Optional.of(modCxlBy);
            case "ReasonCode" -> Optional.of(reasonCode);
            case "AuctionNumber" -> Optional.of(auctionNumber);
            case "OpBrokerId" -> Optional.of(opBrokerId);
            case "Suspended" -> Optional.of(suspended);
            case "OrderNumber" -> Optional.of(orderNumber);
            case "AccountNumber" -> Optional.of(accountNumber);
            case "BookType" -> Optional.of(bookType);
            case "BuySell" -> Optional.of(buySell);
            case "DisclosedVol" -> Optional.of(disclosedVol);
            case "DisclosedVolRemaining" -> Optional.of(disclosedVolRemaining);
            case "TotalVolRemaining" -> Optional.of(totalVolRemaining);
            case "Volume" -> Optional.of(volume);
            case "VolumeFilledToday" -> Optional.of(volumeFilledToday);
            case "Price" -> Optional.of(price);
            case "TriggerPrice" -> Optional.of(triggerPrice);
            case "ReverseLegSettlDate" -> Optional.of(reverseLegSettlDate);
            case "EntryDateTime" -> Optional.of(entryDateTime);
            case "MinFillAon" -> Optional.of(minFillAon);
            case "LastModified" -> Optional.of(lastModified);
            case "StOrderFlags" -> Optional.of(stOrderFlags);
            case "BranchId" -> Optional.of(branchId);
            case "TraderId" -> Optional.of(traderId);
            case "BrokerId" -> Optional.of(brokerId);
            case "OeRemarks" -> Optional.of(oeRemarks);
            case "TransactionId" -> Optional.of(transactionId);
            case "Settlor" -> Optional.of(settlor);
            case "ProClient" -> Optional.of(proClient);
            case "SettlementPeriod" -> Optional.of(settlementPeriod);
            case "NnfField" -> Optional.of(nnfField);
            case "ExecTimeStamp" -> Optional.of(execTimeStamp);
            case "OrderType" -> Optional.of(orderType);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderModificationConfirmationResponseMessage message)) {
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
        if (!(other instanceof OrderModificationConfirmationResponseMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
