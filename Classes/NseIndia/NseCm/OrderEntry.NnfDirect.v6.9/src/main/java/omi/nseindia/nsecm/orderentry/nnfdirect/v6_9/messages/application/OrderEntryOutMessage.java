package omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.branches.GoodTillDate;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.AccountNumberField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.AlgoIdField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.AuctionNumberField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.BookTypeField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.BranchIdField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.BrokerIdField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.BuySellField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.CompetitorPeriodField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.DisclosedVolField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.DisclosedVolRemainingField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.EntryDateTimeField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.ExecTimeStampField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.LastActivityReferenceField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.LastModifiedField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.MinFillAonField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.ModCxlByField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.NnfFieldField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.OeRemarksField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.OpBrokerIdField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.OrderNumberField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.PanField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.ParticipantTypeField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.PriceField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.ProClientField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.ReasonCodeField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.SettlementTypeField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.SettlorField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.SolicitorPeriodField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.StAddtnlOrderFlagsField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.StOrderFlagsField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.SuspendedField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.TotalVolRemainingField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.TraderIdField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.TriggerPriceField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.VolumeField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.VolumeFilledTodayField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.structs.SecInfo;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.Field;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.Message;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.PrintOptions;

/**
 * Represents the OrderEntryOutMessage message from the OrderEntry protocol.
 *
 * <p>Sent as PRICE_CONFIRMATION, ORDER_MOD_REJECT, QUICK_CANCEL_OUT, ORDER_CANCEL_REJECT, and others</p>
 */
public final class OrderEntryOutMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 250;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Entry Out Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 1, 1, 7, 1, 10, 4, 170, 4, 188, 2, 198, 1, 200, 50 };

    /**
     * Since only exchange can initiate the auction, this field should not be set to ‘I’ for initiator
     */
    private final ParticipantTypeField participantType = new ParticipantTypeField();

    /**
     * This field contains the default competitor period for auction
     */
    private final CompetitorPeriodField competitorPeriod = new CompetitorPeriodField();

    /**
     * This field contains the default solicitor period for auction
     */
    private final SolicitorPeriodField solicitorPeriod = new SolicitorPeriodField();

    /**
     * This field denotes which person has modified or cancelled a particular order
     */
    private final ModCxlByField modCxlBy = new ModCxlByField();

    /**
     * This field contains the reason code for a particular order request rejection or order being frozen
     */
    private final ReasonCodeField reasonCode = new ReasonCodeField();

    /**
     * Auction number is available when initiation of auction is broadcast (Auction Status Change Broadcast)
     */
    private final AuctionNumberField auctionNumber = new AuctionNumberField();

    /**
     * This field will always be blank
     */
    private final OpBrokerIdField opBrokerId = new OpBrokerIdField();

    /**
     * This field specifies whether the security is suspended or not
     */
    private final SuspendedField suspended = new SuspendedField();

    /**
     * This field contains an Order Number assigned to the order
     */
    private final OrderNumberField orderNumber = new OrderNumberField();

    /**
     * If the order is entered on behalf of a trader, the trader account number should be specified in this field
     */
    private final AccountNumberField accountNumber = new AccountNumberField();

    /**
     * This field should contain the type of order
     */
    private final BookTypeField bookType = new BookTypeField();

    /**
     * This field should specify whether the order is a buy or sell
     */
    private final BuySellField buySell = new BuySellField();

    /**
     * This field should specify the quantity that has to be disclosed to the market
     */
    private final DisclosedVolField disclosedVol = new DisclosedVolField();

    /**
     * This field contains the disclosed volume remaining from the original disclosed volume after trade(s)
     */
    private final DisclosedVolRemainingField disclosedVolRemaining = new DisclosedVolRemainingField();

    /**
     * This field specifies the total quantity remaining from the original quantity after trade(s)
     */
    private final TotalVolRemainingField totalVolRemaining = new TotalVolRemainingField();

    /**
     * This field should specify the quantity of the order placed
     */
    private final VolumeField volume = new VolumeField();

    /**
     * This field contains the total quantity traded in a day
     */
    private final VolumeFilledTodayField volumeFilledToday = new VolumeFilledTodayField();

    /**
     * This field should contain the price at which the order is placed
     */
    private final PriceField price = new PriceField();

    /**
     * This field is applicable only for a Stop Loss order and should be a multiple of the tick size
     */
    private final TriggerPriceField triggerPrice = new TriggerPriceField();

    /**
     * This field should be set to zero while sending the order entry request
     */
    private final EntryDateTimeField entryDateTime = new EntryDateTimeField();

    /**
     * Min Fill Aon
     */
    private final MinFillAonField minFillAon = new MinFillAonField();

    /**
     * If the order has been modified, this field contains the time when the order was last modified
     */
    private final LastModifiedField lastModified = new LastModifiedField();

    /**
     * Flags packed into 2 bytes
     */
    private final StOrderFlagsField stOrderFlags = new StOrderFlagsField();

    /**
     * This field should contain the Branch ID to which the broker belongs
     */
    private final BranchIdField branchId = new BranchIdField();

    /**
     * This field should contain the user ID
     */
    private final TraderIdField traderId = new TraderIdField();

    /**
     * This field should contain the trading member ID
     */
    private final BrokerIdField brokerId = new BrokerIdField();

    /**
     * This field may contain any remarks that the dealer can enter about the order in this field
     */
    private final OeRemarksField oeRemarks = new OeRemarksField();

    /**
     * This field contains the ID of the participants who are responsible for settling the trades through the custodians
     */
    private final SettlorField settlor = new SettlorField();

    /**
     * This field should contain one of the following values based on the order entering is on behalf of the broker or a trader
     */
    private final ProClientField proClient = new ProClientField();

    /**
     * This field contains the settlement type
     */
    private final SettlementTypeField settlementType = new SettlementTypeField();

    /**
     * This field should contain a 15 digit a unique identifier for various products deployed as per Exchange circular download ref no
     */
    private final NnfFieldField nnfField = new NnfFieldField();

    /**
     * This field is used to store the time of writing to the order book
     */
    private final ExecTimeStampField execTimeStamp = new ExecTimeStampField();

    /**
     * This field shall contain the PAN (Permanent Account Number / PAN_EXEMPT) - This field shall be mandatory for all orders (client / participant / PRO orders)
     */
    private final PanField pan = new PanField();

    /**
     * For Algo order this field shall contain the Algo ID issued by the exchange
     */
    private final AlgoIdField algoId = new AlgoIdField();

    /**
     * This field should be set to zero while sending the order entry request
     */
    private final LastActivityReferenceField lastActivityReference = new LastActivityReferenceField();

    /**
     * Flags packed into 1 byte
     */
    private final StAddtnlOrderFlagsField stAddtnlOrderFlags = new StAddtnlOrderFlagsField();

    /**
     * SEC_INFO
     */
    private final SecInfo secInfo = new SecInfo();

    /**
     * This field should contain the number of days for a GTD order
     */
    private final GoodTillDate goodTillDate = new GoodTillDate();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(participantType), List.<Field>of(competitorPeriod), List.<Field>of(solicitorPeriod), List.<Field>of(modCxlBy), List.<Field>of(reasonCode), secInfo.fields(), List.<Field>of(auctionNumber), List.<Field>of(opBrokerId), List.<Field>of(suspended), List.<Field>of(orderNumber), List.<Field>of(accountNumber), List.<Field>of(bookType), List.<Field>of(buySell), List.<Field>of(disclosedVol), List.<Field>of(disclosedVolRemaining), List.<Field>of(totalVolRemaining), List.<Field>of(volume), List.<Field>of(volumeFilledToday), List.<Field>of(price), List.<Field>of(triggerPrice), List.<Field>of(entryDateTime), List.<Field>of(minFillAon), List.<Field>of(lastModified), List.<Field>of(stOrderFlags), List.<Field>of(branchId), List.<Field>of(traderId), List.<Field>of(brokerId), List.<Field>of(oeRemarks), List.<Field>of(settlor), List.<Field>of(proClient), List.<Field>of(settlementType), List.<Field>of(nnfField), List.<Field>of(execTimeStamp), List.<Field>of(pan), List.<Field>of(algoId), List.<Field>of(lastActivityReference), List.<Field>of(stAddtnlOrderFlags)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Since only exchange can initiate the auction, this field should not be set to ‘I’ for initiator
     *
     * @return the ParticipantType field
     */
    public ParticipantTypeField participantType() {
        return participantType;
    }

    /**
     * This field contains the default competitor period for auction
     *
     * @return the CompetitorPeriod field
     */
    public CompetitorPeriodField competitorPeriod() {
        return competitorPeriod;
    }

    /**
     * This field contains the default solicitor period for auction
     *
     * @return the SolicitorPeriod field
     */
    public SolicitorPeriodField solicitorPeriod() {
        return solicitorPeriod;
    }

    /**
     * This field denotes which person has modified or cancelled a particular order
     *
     * @return the ModCxlBy field
     */
    public ModCxlByField modCxlBy() {
        return modCxlBy;
    }

    /**
     * This field contains the reason code for a particular order request rejection or order being frozen
     *
     * @return the ReasonCode field
     */
    public ReasonCodeField reasonCode() {
        return reasonCode;
    }

    /**
     * Auction number is available when initiation of auction is broadcast (Auction Status Change Broadcast)
     *
     * @return the AuctionNumber field
     */
    public AuctionNumberField auctionNumber() {
        return auctionNumber;
    }

    /**
     * This field will always be blank
     *
     * @return the OpBrokerId field
     */
    public OpBrokerIdField opBrokerId() {
        return opBrokerId;
    }

    /**
     * This field specifies whether the security is suspended or not
     *
     * @return the Suspended field
     */
    public SuspendedField suspended() {
        return suspended;
    }

    /**
     * This field contains an Order Number assigned to the order
     *
     * @return the OrderNumber field
     */
    public OrderNumberField orderNumber() {
        return orderNumber;
    }

    /**
     * If the order is entered on behalf of a trader, the trader account number should be specified in this field
     *
     * @return the AccountNumber field
     */
    public AccountNumberField accountNumber() {
        return accountNumber;
    }

    /**
     * This field should contain the type of order
     *
     * @return the BookType field
     */
    public BookTypeField bookType() {
        return bookType;
    }

    /**
     * This field should specify whether the order is a buy or sell
     *
     * @return the BuySell field
     */
    public BuySellField buySell() {
        return buySell;
    }

    /**
     * This field should specify the quantity that has to be disclosed to the market
     *
     * @return the DisclosedVol field
     */
    public DisclosedVolField disclosedVol() {
        return disclosedVol;
    }

    /**
     * This field contains the disclosed volume remaining from the original disclosed volume after trade(s)
     *
     * @return the DisclosedVolRemaining field
     */
    public DisclosedVolRemainingField disclosedVolRemaining() {
        return disclosedVolRemaining;
    }

    /**
     * This field specifies the total quantity remaining from the original quantity after trade(s)
     *
     * @return the TotalVolRemaining field
     */
    public TotalVolRemainingField totalVolRemaining() {
        return totalVolRemaining;
    }

    /**
     * This field should specify the quantity of the order placed
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * This field contains the total quantity traded in a day
     *
     * @return the VolumeFilledToday field
     */
    public VolumeFilledTodayField volumeFilledToday() {
        return volumeFilledToday;
    }

    /**
     * This field should contain the price at which the order is placed
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * This field is applicable only for a Stop Loss order and should be a multiple of the tick size
     *
     * @return the TriggerPrice field
     */
    public TriggerPriceField triggerPrice() {
        return triggerPrice;
    }

    /**
     * This field should be set to zero while sending the order entry request
     *
     * @return the EntryDateTime field
     */
    public EntryDateTimeField entryDateTime() {
        return entryDateTime;
    }

    /**
     * Min Fill Aon
     *
     * @return the MinFillAon field
     */
    public MinFillAonField minFillAon() {
        return minFillAon;
    }

    /**
     * If the order has been modified, this field contains the time when the order was last modified
     *
     * @return the LastModified field
     */
    public LastModifiedField lastModified() {
        return lastModified;
    }

    /**
     * Flags packed into 2 bytes
     *
     * @return the StOrderFlags field
     */
    public StOrderFlagsField stOrderFlags() {
        return stOrderFlags;
    }

    /**
     * This field should contain the Branch ID to which the broker belongs
     *
     * @return the BranchId field
     */
    public BranchIdField branchId() {
        return branchId;
    }

    /**
     * This field should contain the user ID
     *
     * @return the TraderId field
     */
    public TraderIdField traderId() {
        return traderId;
    }

    /**
     * This field should contain the trading member ID
     *
     * @return the BrokerId field
     */
    public BrokerIdField brokerId() {
        return brokerId;
    }

    /**
     * This field may contain any remarks that the dealer can enter about the order in this field
     *
     * @return the OeRemarks field
     */
    public OeRemarksField oeRemarks() {
        return oeRemarks;
    }

    /**
     * This field contains the ID of the participants who are responsible for settling the trades through the custodians
     *
     * @return the Settlor field
     */
    public SettlorField settlor() {
        return settlor;
    }

    /**
     * This field should contain one of the following values based on the order entering is on behalf of the broker or a trader
     *
     * @return the ProClient field
     */
    public ProClientField proClient() {
        return proClient;
    }

    /**
     * This field contains the settlement type
     *
     * @return the SettlementType field
     */
    public SettlementTypeField settlementType() {
        return settlementType;
    }

    /**
     * This field should contain a 15 digit a unique identifier for various products deployed as per Exchange circular download ref no
     *
     * @return the NnfField field
     */
    public NnfFieldField nnfField() {
        return nnfField;
    }

    /**
     * This field is used to store the time of writing to the order book
     *
     * @return the ExecTimeStamp field
     */
    public ExecTimeStampField execTimeStamp() {
        return execTimeStamp;
    }

    /**
     * This field shall contain the PAN (Permanent Account Number / PAN_EXEMPT) - This field shall be mandatory for all orders (client / participant / PRO orders)
     *
     * @return the Pan field
     */
    public PanField pan() {
        return pan;
    }

    /**
     * For Algo order this field shall contain the Algo ID issued by the exchange
     *
     * @return the AlgoId field
     */
    public AlgoIdField algoId() {
        return algoId;
    }

    /**
     * This field should be set to zero while sending the order entry request
     *
     * @return the LastActivityReference field
     */
    public LastActivityReferenceField lastActivityReference() {
        return lastActivityReference;
    }

    /**
     * Flags packed into 1 byte
     *
     * @return the StAddtnlOrderFlags field
     */
    public StAddtnlOrderFlagsField stAddtnlOrderFlags() {
        return stAddtnlOrderFlags;
    }

    /**
     * SEC_INFO
     *
     * @return the SecInfo record
     */
    public SecInfo secInfo() {
        return secInfo;
    }

    /**
     * This field should contain the number of days for a GTD order
     *
     * @return the GoodTillDate record
     */
    public GoodTillDate goodTillDate() {
        return goodTillDate;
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
        if (!secInfo.parseFrom(data, cursor, end - 224)) {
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
        if (!goodTillDate.parseFrom(data, cursor, end - 162)) {
            return false;
        }
        cursor += goodTillDate.byteLength();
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
        if (!settlor.parse(data, cursor)) {
            return false;
        }
        cursor += SettlorField.BYTE_LENGTH;
        if (!proClient.parse(data, cursor)) {
            return false;
        }
        cursor += ProClientField.BYTE_LENGTH;
        if (!settlementType.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementTypeField.BYTE_LENGTH;
        if (!nnfField.parse(data, cursor)) {
            return false;
        }
        cursor += NnfFieldField.BYTE_LENGTH;
        if (!execTimeStamp.parse(data, cursor)) {
            return false;
        }
        cursor += ExecTimeStampField.BYTE_LENGTH;
        cursor += 4; // padding
        if (!pan.parse(data, cursor)) {
            return false;
        }
        cursor += PanField.BYTE_LENGTH;
        if (!algoId.parse(data, cursor)) {
            return false;
        }
        cursor += AlgoIdField.BYTE_LENGTH;
        cursor += 2; // padding
        if (!lastActivityReference.parse(data, cursor)) {
            return false;
        }
        cursor += LastActivityReferenceField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!stAddtnlOrderFlags.parse(data, cursor)) {
            return false;
        }
        cursor += StAddtnlOrderFlagsField.BYTE_LENGTH;

        return true;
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
        cursor = goodTillDate.encode(data, cursor);
        cursor = entryDateTime.encode(data, cursor);
        cursor = minFillAon.encode(data, cursor);
        cursor = lastModified.encode(data, cursor);
        cursor = stOrderFlags.encode(data, cursor);
        cursor = branchId.encode(data, cursor);
        cursor = traderId.encode(data, cursor);
        cursor = brokerId.encode(data, cursor);
        cursor = oeRemarks.encode(data, cursor);
        cursor = settlor.encode(data, cursor);
        cursor = proClient.encode(data, cursor);
        cursor = settlementType.encode(data, cursor);
        cursor = nnfField.encode(data, cursor);
        cursor = execTimeStamp.encode(data, cursor);
        if (buffer != null && buffer.length >= 174) {
            System.arraycopy(buffer, 170, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = pan.encode(data, cursor);
        cursor = algoId.encode(data, cursor);
        if (buffer != null && buffer.length >= 190) {
            System.arraycopy(buffer, 188, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = lastActivityReference.encode(data, cursor);
        if (buffer != null && buffer.length >= 199) {
            System.arraycopy(buffer, 198, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = stAddtnlOrderFlags.encode(data, cursor);
        if (buffer != null && buffer.length >= 250) {
            System.arraycopy(buffer, 200, data, cursor, 50); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 50, (byte) 0); // padding
        }
        cursor += 50;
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
        goodTillDate.clear();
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
        return goodTillDate.isRecognized();
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!goodTillDate.isValid()) {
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
            case "EntryDateTime" -> Optional.of(entryDateTime);
            case "MinFillAon" -> Optional.of(minFillAon);
            case "LastModified" -> Optional.of(lastModified);
            case "StOrderFlags" -> Optional.of(stOrderFlags);
            case "BranchId" -> Optional.of(branchId);
            case "TraderId" -> Optional.of(traderId);
            case "BrokerId" -> Optional.of(brokerId);
            case "OeRemarks" -> Optional.of(oeRemarks);
            case "Settlor" -> Optional.of(settlor);
            case "ProClient" -> Optional.of(proClient);
            case "SettlementType" -> Optional.of(settlementType);
            case "NnfField" -> Optional.of(nnfField);
            case "ExecTimeStamp" -> Optional.of(execTimeStamp);
            case "Pan" -> Optional.of(pan);
            case "AlgoId" -> Optional.of(algoId);
            case "LastActivityReference" -> Optional.of(lastActivityReference);
            case "StAddtnlOrderFlags" -> Optional.of(stAddtnlOrderFlags);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderEntryOutMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(goodTillDate.diffFields(message.goodTillDate));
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
            goodTillDate.toFormattedString(builder, options);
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
        goodTillDate.toFormattedString(builder, nested);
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
        if (!(other instanceof OrderEntryOutMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && goodTillDate.equals(message.goodTillDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, goodTillDate);
    }
}
